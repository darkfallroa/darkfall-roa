using System.Windows;
using System.Windows.Controls;
using System.Windows.Media;
using System.Diagnostics;
using System.Text.Json;
using System.Net;
using System.Net.Sockets;

sealed partial class ConsoleWindow : Window
{
    readonly string folder = Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.LocalApplicationData), "Darkfall Roa");
    readonly StackPanel body = new() { Margin = new Thickness(28, 0, 28, 20) };
    readonly TextBlock status = new() { TextWrapping = TextWrapping.Wrap, Margin = new Thickness(0, 16, 0, 0) };
    bool TryLimit(out int limit){limit=0;var s=capacity.Text.Trim();return s.Length==0||int.TryParse(s,out limit)&&limit>=0;}
    readonly TextBox capacity=new(){Text=""}; // empty or 0 = unlimited
    readonly TextBox port = new() { Text = "49570" }, name = new(), host = new() { Text = "localhost" };
    readonly PasswordBox password = new(), next = new();
    readonly CheckBox remote = new() { Content = "Allow connections from other computers" }, open = new() { Content = "Allow registration" };
    Gateway? server;
    World? world;
    TicketPipe? pipe;
    bool changing;
    readonly TextBlock nodes = new() { TextWrapping = TextWrapping.Wrap };
    readonly System.Windows.Threading.DispatcherTimer timer = new() { Interval = TimeSpan.FromSeconds(1) };
    string Runtime()
    {
        var config = Path.Combine(AppContext.BaseDirectory, "world.json");
        return File.Exists(config) ? Path.GetFullPath(JsonSerializer.Deserialize<string[]>(File.ReadAllText(config))![0], AppContext.BaseDirectory) : Path.Combine(AppContext.BaseDirectory, "runtime");
    }
    async void ManageBackup(bool restore)
    {
        if (server != null || accounts != null || changing || world != null) { status.Text = "Stop the world and account server before managing backups."; return; }
        changing = true; body.IsEnabled = false;
        try
        {
            if (restore)
            {
                var dialog = new Microsoft.Win32.OpenFileDialog { InitialDirectory = Path.Combine(folder, "Backups"), Filter = "World backup|*.zip" };
                if (dialog.ShowDialog() != true || MessageBox.Show("Restore this trusted backup? The current world will be backed up first.", "Darkfall Roa", MessageBoxButton.YesNo) != MessageBoxResult.Yes) return;
                var file = dialog.FileName;
                await Task.Run(() => Backup.Restore(folder, Runtime(), file));
                status.Text = "Backup restored.";
            }
            else
            {
                var archive = await Task.Run(() => Backup.Save(folder, Runtime()));
                status.Text = "Backup saved to " + archive;
            }
        }
        catch { status.Text = "Backup operation failed. Check available space and the selected files."; }
        finally { body.IsEnabled = true; changing = false; }
    }
    async void StartWorld()
    {
        if (changing || world != null || accounts == null) { status.Text = "Start accounts first, then start the world once."; return; }
        changing = true;
        try
        {
            var root = Path.Combine(AppContext.BaseDirectory, "runtime");
            var config = Path.Combine(AppContext.BaseDirectory, "world.json");
            string[] paths = File.Exists(config) ? JsonSerializer.Deserialize<string[]>(File.ReadAllText(config))! : new[] { "runtime", "runtime/server-classes", "runtime/data-view" };
            string Resolve(string path) => Path.GetFullPath(path, AppContext.BaseDirectory);
            root = Resolve(paths[0]);
            if (!File.Exists(Path.Combine(root, "java/bin/java.exe"))) throw new FileNotFoundException();
            pipe = new TicketPipe(accounts);
            world = new World(root, Resolve(paths[1]), Resolve(paths[2]), pipe.Id,memory.SelectedIndex);
            timer.Start();Page(0);
            foreach (var part in new[] { "dbgate", "stats102", "gl300", "gld101", "ai400", "frontend" })
            {
                var child = world.Start(part);
                await Task.Delay(5000);
                if (child.HasExited) throw new IOException();
            }
            status.Text="Connecting world services...";
            await world.WaitReady();
            server!.GameRoot=root;server.GamePort = World.GamePort;status.Text="World links connected.";
        }
        catch { status.Text = "World startup failed. Check runtime files and logs. Stop the world before retrying."; }
        finally { changing = false; }
    }
    async void StopAll(bool restart)
    {
        if(changing)return;
        if(world!=null)await StopWorld();
        if(world!=null)return;
        try{
            Stop();Page(0);
            if(restart){Start();if(server!=null)StartWorld();}
        }catch{status.Text="Could not restart. Check the port and host settings.";}
    }
    async Task StopWorld()
    {
        if (changing || world == null) return;
        changing = true;
        status.Text = "Waiting for logout and world save...";
        try
        {
            server!.GamePort = 0; var saving=world.SaveAndStop();
            var clock=System.Diagnostics.Stopwatch.StartNew();
            while(!saving.IsCompleted){
                status.Text=$"Disconnecting players and saving | {clock.Elapsed.TotalSeconds:F0}s elapsed | Allow at least 90s";
                await Task.WhenAny(saving,Task.Delay(500));
            }
            await saving;
            timer.Stop(); nodes.Text = "World stopped"; world = null; pipe?.Dispose(); pipe = null;
            status.Text = "World stopped.";
        }
        catch { status.Text = "Shutdown incomplete. Check the save acknowledgement before retrying."; }
        finally { changing = false; }
    }
    Accounts? accounts;
    readonly Dictionary<string, string> pins;
    string FileName => Path.Combine(folder, "servers.json");
    readonly ComboBox list = new(), characters = new() { MinWidth = 170 };
    readonly TextBox level = new() { Text = "0" }, title = new() { Text = "Darkfall Roa" };
    readonly CheckBox remember = new() { Content = "Remember this account on this PC", Foreground = Brushes.White };
    string Vault(string key) => Path.Combine(folder, Convert.ToHexString(SHA256.HashData(System.Text.Encoding.UTF8.GetBytes(key))) + ".dat");
    string session="",sessionServer="";
    void LoadLogin(string key)
    {
        password.Clear(); name.Clear(); remember.IsChecked = false; characters.Items.Clear(); characters.Items.Add("Create character"); characters.SelectedIndex = 0;
        session="";sessionServer=key;
        if (!File.Exists(Vault(key))) return;
        try
        {
            var entry = JsonSerializer.Deserialize<string[]>(ProtectedData.Unprotect(File.ReadAllBytes(Vault(key)), System.Text.Encoding.UTF8.GetBytes(key), DataProtectionScope.CurrentUser))!;
            if(entry.Length!=3 || entry[2]!="session")return; name.Text=entry[0];session=entry[1];remember.IsChecked=true;
        }
        catch { status.Text = "Sign in again to refresh saved credentials."; }
    }
    sealed record Display(string Root,int Selected,bool FullScreen);
    string clientRoot=AppContext.BaseDirectory;
    readonly ComboBox resolution = new() { ItemsSource = new[] { "1280x720", "1600x900", "1920x1080", "2560x1440" }, SelectedIndex = 0 };
    readonly CheckBox fullscreen = new() { Content = "Full screen", Foreground = Brushes.White };
    Action RefreshUsers=()=>{};
    void ShowLogs()
    {
        var logs = Path.Combine(Runtime(), "logs");
        if (!Directory.Exists(logs)) { status.Text = "No world logs yet."; return; }
        var box = new TextBox { IsReadOnly = true, TextWrapping = TextWrapping.Wrap, VerticalScrollBarVisibility = ScrollBarVisibility.Auto };
        var files = new ComboBox { ItemsSource = Directory.GetFiles(logs, "*.log").Select(Path.GetFileName).ToArray() };
        string raw="";
        var filter=new TextBox{ToolTip="Filter log lines",Padding=new Thickness(6)};
        void Update(){
            box.Text=string.Join(Environment.NewLine,raw.Split('\n').Where(line=>line.Contains(filter.Text,StringComparison.OrdinalIgnoreCase)).Select(line=>line.TrimEnd('\r')));
            box.ScrollToEnd();
        }
        filter.TextChanged+=(_,_)=>Update();
        files.SelectionChanged += (_, _) =>
        {
            try
            {
                using var stream = new FileStream(Path.Combine(logs, (string)files.SelectedItem), FileMode.Open, FileAccess.Read, FileShare.ReadWrite);
                stream.Position = Math.Max(0, stream.Length - 64000);
                using var reader = new StreamReader(stream); raw=reader.ReadToEnd(); Update();
            }
            catch { box.Text = "Log unavailable."; }
        };
        var panel = new DockPanel{Resources=StyleBook.Create()}; DockPanel.SetDock(files, Dock.Top); panel.Children.Add(files); DockPanel.SetDock(filter,Dock.Top);panel.Children.Add(filter);panel.Children.Add(box); files.SelectedIndex = 0;
        new Window { Title = "Darkfall Roa server logs", Owner = this, Background=Background,Foreground=Foreground,Content = panel, Width = 850, Height = 540 }.Show();
    }
    void RefreshList()
    {
        list.ItemsSource = pins.Keys.ToArray();
        File.WriteAllText(FileName, JsonSerializer.Serialize(pins));
    }
    void Label(string s) => body.Children.Add(new TextBlock { Text = s, Margin = new Thickness(0, 8, 0, 4) });
    void Field(string s, Control c) {
        Label(s);
        c.Padding=new Thickness(8,5,8,5);
        if(c is TextBox or PasswordBox){
            c.Background=new SolidColorBrush(Color.FromRgb(30,48,63));c.Foreground=Brushes.White;
            c.BorderBrush=new SolidColorBrush(Color.FromRgb(70,91,105));
        }
        body.Children.Add(c);
    }
    void Row(params (string text, Action action)[] items)
    {
        var row = new WrapPanel(); body.Children.Add(row);
        foreach (var item in items)
        {
            var b = new Button { Content = item.text, Padding = new Thickness(14, 7, 14, 7), Margin = new Thickness(0, 10, 8, 0) };
            bool primary=item.text is "Continue" or "Create server" or "Sign in" or "Play" or "Start world" or "Start" or "Start all";
            b.Background=primary?Brushes.Wheat:new SolidColorBrush(Color.FromRgb(40,63,80));
            b.Foreground=primary?Brushes.Black:Brushes.WhiteSmoke;
            b.BorderThickness=new Thickness(0);
            b.FontWeight=FontWeights.SemiBold;
            b.Cursor=System.Windows.Input.Cursors.Hand;
            b.Click += (_, _) => { try { item.action(); } catch { status.Text = "Action failed. Check port and storage access."; } };
            row.Children.Add(b);
        }
    }
    async void Verify()
    {
        try
        {
            status.Text = "Checking installed files...";
            int n = await Task.Run(() => Distribution.Check(clientRoot, null));
            status.Text = n == 0 ? "All listed files match." : n + " files need repair. Run Setup and choose Repair.";
        }
        catch { status.Text = "Cannot verify. Run Setup from the original package."; }
    }
    async void Friends()
    {
        if (server == null || remote.IsChecked != true) { status.Text = "Enable outside connections before starting the account server."; return; }
        try
        {
            var addr = LanProof.Address().ToString();
            var check = await Gateway.Send(addr, int.Parse(port.Text), new("status"), pin => server?.Fingerprint == pin);
            status.Text = "Local TLS check: " + check.Status + " at " + addr + ". Forward TCP " + port.Text + " to this PC. Internet reachability is untested.";
        }
        catch { status.Text = "LAN check failed. Check your network and local permissions."; }
    }
    void Start()
    {
        if (server != null) return;
        if(!TryLimit(out int limit)){status.Text="Leave the player limit empty for unlimited, or enter a positive number.";Navigate(2);return;}
        if(!int.TryParse(port.Text,out int number)||number<1024||number>65535||number>World.PortBase&&number<=World.GamePort){
            status.Text="Choose a port from 1024 to 65535 outside the world service range.";Navigate(2);return;
        }
        accounts ??= new Accounts(Path.Combine(folder, "accounts.db"));
        if (accounts.Empty)
        {
            var reply = accounts.Run(new("register", name.Text, password.Password), "admin", true);
            if (reply.Status != "Created") { status.Text = "Admin setup: " + reply.Status; accounts.Dispose(); accounts = null; return; }
            accounts.Run(new("level", name.Text, "", "16"), "admin", true); password.Clear();
        }
        accounts.Open = open.IsChecked == true;
        SaveHost();

        server = new Gateway(accounts, folder, int.Parse(port.Text), remote.IsChecked == true){PlayerLimit=limit,ServerName=title.Text};
        port.IsEnabled = remote.IsEnabled = false;
        status.Text = title.Text + " / " + (remote.IsChecked == true ? "External connections enabled" : "Local only") + "  /  TCP " + port.Text + "\nCertificate SHA-256\n" + server.Fingerprint;
    }
    void Stop() { if (world != null || changing) throw new InvalidOperationException(); server?.Dispose(); server = null; accounts?.Dispose(); accounts = null; port.IsEnabled = remote.IsEnabled = true; status.Text = "Stopped"; }
    void Admin(string action)
    {
        status.Text = accounts?.Run(new(action, name.Text, password.Password, level.Text), "admin", true).Status ?? "Start the account server first";
        password.Clear();RefreshUsers();
    }
    sealed record Choice(int Id,string Label){public override string ToString()=>Label;}
    async void Send(string action)
    {
        string address = host.Text.Trim().ToLowerInvariant();
        if (!int.TryParse(port.Text, out int number) || number < 1 || number > 65535) { status.Text = "Invalid port"; return; }
        string key = address + ":" + number;
        pins.TryGetValue(key, out var expected);
        string? seen = null;
        uint character = characters.SelectedItem is Choice value ? (uint)value.Id : 0;
        var dimensions = resolution.Text.Split('x');
        string root = clientRoot;
        if (action == "play" && !File.Exists(Path.Combine(root, "client/darkfall.exe"))) { status.Text = "Client package missing."; return; }
        if(action=="play"){
            try{Game.Render(root,int.Parse(dimensions[0]),int.Parse(dimensions[1]),fullscreen.IsChecked==true);}
            catch(FileNotFoundException e){status.Text="Client files missing. "+e.Message+" Run Verify files.";return;}
            catch{status.Text="Cannot prepare the client. Check the installation folder and write access.";return;}
        }
        var request = new Request(action, name.Text, action is "status" or "logout" ? "" : password.Password, action == "change" ? next.Password : "",key==sessionServer && action is ("play" or "login" or "logout")?session:"");
        busy=true;password.Clear(); next.Clear(); body.IsEnabled = false;
        status.Text=action=="play"?"Starting...":"Connecting...";
        try
        {
            var watch = Stopwatch.StartNew();
            var result = await Gateway.Send(address, number, request, hash =>
            {
                seen = hash;
                return expected != null ? expected == hash : Dispatcher.Invoke(() => MessageBox.Show("Check this SHA-256 fingerprint with the host before trusting " + key + "\n" + hash, "First connection", MessageBoxButton.YesNo) == MessageBoxResult.Yes);
            }, action != "play" ? null : async (stream, ticket) => {
                var elapsed=Stopwatch.StartNew();
                var pulse=new System.Windows.Threading.DispatcherTimer{Interval=TimeSpan.FromSeconds(1)};
                string marker=Path.Combine(root,"client/temp/graphics-ready");
                bool first=!File.Exists(marker);
                void Progress(){
                    status.Text=first&&elapsed.Elapsed.TotalMinutes<5
                        ? $"Preparing graphics, first start only… {elapsed.Elapsed:mm\\:ss} elapsed. Loading may stay at 100% for several minutes."
                        : "Playing  ·  Close the game to return.";
                }
                pulse.Tick+=(_,_)=>Progress();Progress();pulse.Start();
                try{
                    await Game.Play(stream,root,request.Name,ticket,int.Parse(dimensions[0]),int.Parse(dimensions[1]),fullscreen.IsChecked==true,character);
                    if(first&&elapsed.Elapsed.TotalSeconds>30)File.WriteAllText(marker,"ready");
                }finally{pulse.Stop();}
            });
            bool closed=action=="play"&&result.Status=="Authenticated";
            string last=Vault(key+"|"+request.Name.ToLowerInvariant())+".character";
            if(closed){
                var before=result.Characters??Array.Empty<int>();
                status.Text="Game closed.";
                try{
                    result=await Gateway.Send(address,number,new Request("login",request.Name,Session:result.Session),hash=>hash==seen);
                    if(result.Status!="Authenticated"){status.Text="Game closed. Sign in again to refresh characters.";return;}
                    var chosen=character!=0?(int)character:(result.Characters??Array.Empty<int>()).Except(before).FirstOrDefault();
                    if(chosen>0)File.WriteAllText(last,chosen.ToString());
                }catch{status.Text="Game closed. Sign in again to refresh characters.";return;}
            }
            if (result.Status == "Authenticated" || action == "change" && result.Status == "Saved")
            {
                session=result.Session;sessionServer=key;
                if (remember.IsChecked == true && session.Length>0) File.WriteAllBytes(Vault(key), ProtectedData.Protect(JsonSerializer.SerializeToUtf8Bytes(new[] { request.Name,session,"session" }), System.Text.Encoding.UTF8.GetBytes(key), DataProtectionScope.CurrentUser));
                else File.Delete(Vault(key));
                if (action == "login"||closed)
                {
                    password.Clear();
                    account=request.Name;Navigate(3);
                    characters.Items.Clear();
                    int pick=0;
                    int.TryParse(File.Exists(last)?File.ReadAllText(last):"",out int previous);
                    foreach(int id in result.Characters??Array.Empty<int>()){
                        if(id==previous)pick=characters.Items.Count;
                        var label=result.Names?.GetValueOrDefault(id);
                        characters.Items.Add(new Choice(id,string.IsNullOrWhiteSpace(label)?$"Character {characters.Items.Count+1}":label));
                    }
                    if (characters.Items.Count < 3) characters.Items.Add("Create character");
                    characters.SelectedIndex = pick;
                }
            }
            pins[key] = seen!; RefreshList();
            if(action=="status"){Page(0);return;}
            if(action=="register"&&result.Status=="Created"){Page(1);status.Text="Account created. Sign in to play.";return;}
            if(action=="logout"||action=="change"&&result.Status=="Saved"){
                File.Delete(Vault(key));account="";session="";Page(1);
            }
            status.Text=result.Status=="Authenticated"?(action=="play"?"Game closed.":"Ready to play."):result.Status;
        }
        catch(InvalidOperationException) when(action=="play"){status.Text="The game stopped before connecting. Check the client logs and verify files.";}
        catch { status.Text = seen == null ? "Server offline or unreachable" : expected != null && expected != seen ? "Certificate changed. Connection blocked. Check with the host." : "Secure request failed or cancelled"; }
        finally { busy=false; body.IsEnabled = true; }
    }
}
