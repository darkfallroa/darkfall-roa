using System.Windows;
using System.Windows.Controls;
using System.Windows.Media;
using System.Text.Json;
using System.Diagnostics;

sealed partial class ConsoleWindow
{
    readonly ComboBox memory=new(){ItemsSource=new[]{"Small   ·   8.5 GB heap limit","Medium   ·   12.75 GB heap limit","Large   ·   17 GB heap limit"},SelectedIndex=0};
    readonly StackPanel nav=new(){VerticalAlignment=VerticalAlignment.Bottom,Margin=new Thickness(18)};
    readonly ScrollViewer form=new(){VerticalScrollBarVisibility=ScrollBarVisibility.Auto};
    readonly bool hosting,preview;

    readonly string[] hostPages={"Overview","Accounts","Settings","Friends can join","Backups","Log"};
    readonly string[] clientPages={"Servers","Sign in","Create account","Play","Settings"};
    readonly string[] steps={"Welcome","Server name","Who can join","Admin account","Memory","Finish"};
    string selected="",account="";
    int page;
    bool busy;
    readonly TextBlock metrics=new(){TextWrapping=TextWrapping.Wrap};
    public void Navigate(int n)=>Page(n);
    string Config=>Path.Combine(folder,"host.json");
    public ConsoleWindow(bool hosting,bool preview=false,string? testFolder=null)
    {
        this.hosting=hosting;this.preview=preview;
        if(testFolder!=null)folder=testFolder;
        if(preview)folder=Path.GetFullPath("local/preview5");
        Directory.CreateDirectory(folder);
        pins=!preview&&File.Exists(FileName)?JsonSerializer.Deserialize<Dictionary<string,string>>(File.ReadAllBytes(FileName))!:new();
        Title="Darkfall Roa "+(hosting?"Server":"Launcher");
        Width=Math.Min(1100,SystemParameters.WorkArea.Width);Height=Math.Min(680,SystemParameters.WorkArea.Height);
        MinWidth=660;MinHeight=370;WindowStartupLocation=WindowStartupLocation.CenterScreen;
        Background=StyleBook.Ink("#0B1823");Foreground=StyleBook.Ink("#E8EDF0");FontFamily=new FontFamily("Segoe UI");FontSize=15;
        Icon=TitleScreen.Icon();
        var shell=new Grid{Resources=StyleBook.Create()};
        shell.ColumnDefinitions.Add(new(){Width=new GridLength(hosting?0.38:0.68,GridUnitType.Star)});
        shell.ColumnDefinitions.Add(new(){Width=new GridLength(1,GridUnitType.Star)});
        var art=new Grid{Background=TitleScreen.Banner(),ClipToBounds=true};
        art.Children.Add(new Border{Background=new LinearGradientBrush(Color.FromArgb(0,9,17,24),Color.FromArgb(230,9,17,24),90)});
        art.Children.Add(new TextBlock{Text="DARKFALL\nR  O  A",FontSize=25,FontFamily=new FontFamily("Constantia"),TextAlignment=TextAlignment.Center,Margin=new Thickness(0,24,0,0),Foreground=Brushes.Wheat});
        art.Children.Add(nav);shell.Children.Add(art);form.Content=body;Grid.SetColumn(form,1);shell.Children.Add(form);Content=shell;
        status.Foreground=Brushes.Wheat;status.Margin=new Thickness(0,0,0,10);
        if(hosting&&!preview&&File.Exists(Config)){
            var v=JsonSerializer.Deserialize<string[]>(File.ReadAllText(Config))!;
            title.Text=v[0];port.Text=v[1];capacity.Text=v.ElementAtOrDefault(2)??"";
            open.IsChecked=v.ElementAtOrDefault(3)=="True";remote.IsChecked=v.ElementAtOrDefault(4)=="True";
            if(int.TryParse(v.ElementAtOrDefault(5),out int index))memory.SelectedIndex=Math.Clamp(index,0,2);
        }
        if(!hosting&&!preview&&File.Exists(Path.Combine(folder,"display.json"))){
            try{var d=JsonSerializer.Deserialize<Display>(File.ReadAllText(Path.Combine(folder,"display.json")))!;
            clientRoot=d.Root;resolution.SelectedIndex=Math.Clamp(d.Selected,0,3);fullscreen.IsChecked=d.FullScreen;}catch{status.Text="Choose your display settings again.";}
        }
        if(preview){title.Text="Agon Highlands";name.Text="Wayfarer";characters.Items.Add("Wayfarer   ·   01");characters.SelectedIndex=0;}
        timer.Tick+=(_,_)=>{if(world!=null){metrics.Text=world.Status;server!.Population=world.PlayerCount;
          if(!changing&&world.Crashed){server.GamePort=0;status.Text="A service stopped. Save and stop before restarting.";}}};
        Closed+=(_,_)=>refresh?.Cancel();
        Closing+=(_,e)=>{if(world!=null||changing){e.Cancel=true;status.Text="Stop the server before closing.";}};
        Closed+=(_,_)=>Stop();
        Page(hosting&&!preview&&!File.Exists(Config)?10:0);
    }
    void Note(string value,double size=15){
        body.Children.Add(new TextBlock{Text=value,FontSize=size,Foreground=StyleBook.Ink("#B4C9D7"),TextWrapping=TextWrapping.Wrap,Margin=new Thickness(0,6,0,10),LineHeight=size*1.45});
    }
    void Link(string text,int n,bool active){
        var b=new Button{Content=text,HorizontalContentAlignment=HorizontalAlignment.Left,Margin=new Thickness(0,2,0,2),Padding=new Thickness(14,8,10,8),
            Foreground=active?StyleBook.Ink("#112332"):Brushes.WhiteSmoke,Background=active?Brushes.Wheat:StyleBook.Ink("#DB122532")};
        b.Click+=(_,_)=>{if(!busy&&!changing)Page(n);};nav.Children.Add(b);
    }
    CancellationTokenSource? refresh;
    void Page(int n){
        refresh?.Cancel();
        refresh?.Dispose();
        refresh=!hosting&&!preview&&n==0?new CancellationTokenSource():null;
        page=n;body.Children.Clear();nav.Children.Clear();status.Text="";form.ScrollToTop();
        var wizard=n>=10;
        if(wizard)nav.Children.Add(new TextBlock{Text=$"SETUP    {n-9} / 6",Foreground=Brushes.Wheat,Margin=new Thickness(10)});
        else if(hosting){for(int i=0;i<6;i++)Link(hostPages[i],i,i==n);}
        else{
            Link("Servers",0,n==0);
            if(selected!=""&&account==""){Link("Sign in",1,n==1);Link("Create account",2,n==2);}
            if(account!="")Link("Play",3,n==3);
            Link("Settings",4,n==4);
        }
        body.Children.Add(new TextBlock{Text=hosting?"D A R K F A L L    /    H O S T":"D A R K F A L L    /    R O A",FontSize=12,Foreground=Brushes.Wheat,Margin=new Thickness(0,32,0,12)});
        body.Children.Add(new TextBlock{Text=wizard?steps[n-10]:(hosting?hostPages:clientPages)[n],FontSize=34,FontFamily=new FontFamily("Constantia"),Margin=new Thickness(0,0,0,14)});
        body.Children.Add(status);
        if(wizard)Wizard(n);else if(hosting)HostPage(n);else ClientPage(n);
    }
    void SaveHost(){
        File.WriteAllText(Config,JsonSerializer.Serialize(new[]{title.Text,port.Text,capacity.Text,open.IsChecked.ToString(),remote.IsChecked.ToString(),memory.SelectedIndex.ToString()}));
    }
    void Wizard(int n){
        switch(n){
            case 10:Note("Host a world of your own",22);Note("Choose a name, decide who can join and create the account you’ll use to manage the world. Your data stays on this computer.");break;
            case 11:Field("Name shown in the server list",title);Field("TCP port",port);break;
            case 12:Note("Leave both options off for a private world on this computer.");body.Children.Add(remote);body.Children.Add(open);Field("Maximum players (empty = unlimited)",capacity);break;
            case 13:Field("Administrator name",name);Field("Password",password);Note("Use 3–24 letters, numbers or underscores for the name and 10–128 characters for the password.");break;
            case 14:MemoryOptions();break;
            case 15:Note(title.Text,22);Note($"TCP {port.Text}   ·   {(TryLimit(out int cap)&&cap>0?cap+" players max":"unlimited players")}\n{(remote.IsChecked==true?"Network access":"This computer only")}\nAdministrator   {name.Text}\n{memory.SelectedItem}");break;
        }
        void ContinueSetup(){
            if(n==11&&(string.IsNullOrWhiteSpace(title.Text)||title.Text.Length>60||!ValidPort())){status.Text="Enter a name of up to 60 characters and a valid port.";return;}
            if(n==12&&!TryLimit(out _)){status.Text="Leave the player limit empty for unlimited, or enter a positive number.";return;}
            if(n==13&&(!System.Text.RegularExpressions.Regex.IsMatch(name.Text,@"\A[A-Za-z0-9_]{3,24}\z")||password.Password.Length is <10 or >128)){status.Text="Check the name and password length.";return;}
            if(n<15){Page(n+1);return;}
            if(!preview){
                using var store=new Accounts(Path.Combine(folder,"accounts.db"));
                if(store.Empty){
                    var result=store.Run(new("register",name.Text,password.Password),"admin",true);
                    if(result.Status!="Created"){status.Text=result.Status;return;}
                    store.Run(new("level",name.Text,"","16"),"admin",true);
                }
                SaveHost();
            }
            password.Clear();name.Clear();Page(0);
        }
        var nextStep=(n==15?"Create server":"Continue",(Action)ContinueSetup);
        if(n>10)Row(("Back",()=>Page(n-1)),nextStep);else Row(nextStep);

    }
    bool ValidPort()=>int.TryParse(port.Text,out int number)&&number>=1024&&number<=65535&&(number<=World.PortBase||number>World.GamePort);
    void MemoryOptions(){
        Field("Server memory",memory);
        Note("Use Small for a private world. Plan for at least 12 GB of RAM with Windows, and more if playing here too.");
        Note("Available to this process   "+(GC.GetGCMemoryInfo().TotalAvailableMemoryBytes/1073741824.0).ToString("F1")+" GB");
    }
    void HostPage(int n){
        switch(n){
            case 0:
                Note(title.Text,23);Note((remote.IsChecked==true?"Network enabled":"This computer only")+"   ·   TCP "+port.Text);
                metrics.Text=world?.Status??(preview?"3 online    01:12:08 uptime    2620 MB":"Stopped    ·    0 online");
                body.Children.Add(metrics);
                Row((world==null&&!preview?"Start":"Stop",()=>{if(changing)return;if(world==null){Start();if(server!=null)StartWorld();}else StopAll(false);}));
                foreach(var part in new[]{"dbgate","stats102","gl300","gld101","ai400","frontend"}){
                    var label=part switch{"dbgate"=>"Database","stats102"=>"Statistics","gl300"=>"World","gld101"=>"Guilds","ai400"=>"Creatures",_=>"Connections"};
                    var state=new TextBlock{ToolTip=part,Margin=new Thickness(0,5,0,5)};
                    void Update(){bool on=preview||world?.Running(part)==true;state.Foreground=StyleBook.Ink(on?"#91DFC2":"#99AFC0");state.Text="●    "+label+"     "+(on?"Running":"Stopped");}
                    Update();EventHandler tick=(_,_)=>Update();timer.Tick+=tick;state.Unloaded+=(_,_)=>timer.Tick-=tick;
                    body.Children.Add(state);
                }

                if(server!=null)Note("Certificate fingerprint\n"+server.Fingerprint,13);
                break;
            case 1:AccountPage();break;
            case 2:
                if(server!=null){Note("Stop the server to change its settings.");return;}
                Field("Server name",title);Field("Port",port);Field("Maximum players (empty = unlimited)",capacity);body.Children.Add(remote);body.Children.Add(open);MemoryOptions();
                Row(("Save settings",()=>{if(!ValidPort()||!TryLimit(out _)||string.IsNullOrWhiteSpace(title.Text)){status.Text="Check name, port and player limit (empty = unlimited).";return;}SaveHost();status.Text="Settings saved."; }));break;
            case 3:
                Note("1   Enable network access in Settings and start the server.");
                Note("2   Forward TCP "+port.Text+" in your router to this computer’s LAN address.");
                Note("3   Share your public address or DNS name with friends. A local check cannot confirm router forwarding.");
                Row(("Check connection",Friends),("Copy LAN address",()=>Clipboard.SetText(LanProof.Address()+":"+port.Text)));break;
            case 4:Note("Create a private copy of your world and accounts while the server is stopped, or restore a previous copy.");Row(("Create backup",()=>ManageBackup(false)),("Restore backup",()=>ManageBackup(true)));break;
            case 5:Note("Open the server logs to choose a service and search its latest messages. Logs appear after the first start.");Row(("Open logs",ShowLogs));break;
        }
    }
    void AccountPage(){
        var search=new TextBox{ToolTip="Search by account name"};
        var rows=new StackPanel();
        Field("Search accounts",search);
        body.Children.Add(new ScrollViewer{Content=rows,Height=170,VerticalScrollBarVisibility=ScrollBarVisibility.Auto});
        Note("Select an account to manage it.");
        var chosen=new TextBlock{Foreground=Brushes.Wheat};body.Children.Add(chosen);
        RefreshUsers=()=>{
            rows.Children.Clear();
            var entries=preview?new List<Accounts.UserRow>{new("Wayfarer",0,"Allowed",2),new("Keeper",16,"Allowed",1),new("Ranger",0,"Banned",1)}:accounts?.Search(search.Text)??new();
            foreach(var entry in entries){
                var b=new Button{HorizontalContentAlignment=HorizontalAlignment.Left,Margin=new Thickness(0,2,0,2),Content=$"{entry.Account}    ·    GM {entry.GM}    ·    {entry.Access}    ·    Characters {entry.Characters}"};
                b.Click+=(_,_)=>{name.Text=entry.Account;level.Text=entry.GM.ToString();chosen.Text=entry.Account;};
                rows.Children.Add(b);
            }
        };
        search.TextChanged+=(_,_)=>RefreshUsers();RefreshUsers();
        if(accounts==null&&!preview){Note("Start the server to manage accounts.");return;}
        void Edit(bool create){
            if(!create&&chosen.Text==""){status.Text="Select an account first.";return;}
            var user=new TextBox{Text=create?"":name.Text,IsReadOnly=!create};var secret=new PasswordBox();
            if(!Dialog(create?"Create account":"Reset password",("Account name",user),("New password",secret)))return;
            name.Text=user.Text;password.Password=secret.Password;Admin(create?"register":"reset");chosen.Text="";
        }
        void Change(string action){if(chosen.Text==""){status.Text="Select an account first.";return;}Admin(action);}
        Row(("Create",()=>Edit(true)),("Reset password",()=>Edit(false)),("Ban",()=>Change("ban")),("Unban",()=>Change("unban")));
        Field("Access level   ·   0 player, 15 GM, 16 administrator",level);Row(("Set level",()=>Change("level")));
    }
    bool Dialog(string caption,params (string label,Control field)[] fields){
        var pane=new StackPanel{Margin=new Thickness(24),Resources=StyleBook.Create()};
        var w=new Window{Title=caption,Background=Background,Foreground=Foreground,Content=pane,Width=410,SizeToContent=SizeToContent.Height,Owner=this,WindowStartupLocation=WindowStartupLocation.CenterOwner};
        foreach(var (label,control) in fields){pane.Children.Add(new TextBlock{Text=label,Margin=new Thickness(0,8,0,6)});pane.Children.Add(control);}
        var save=new Button{Content=caption,IsDefault=true,Margin=new Thickness(0,20,0,0)};
        save.Click+=(_,_)=>w.DialogResult=true;pane.Children.Add(save);
        pane.Children.Add(new Button{Content="Cancel",IsCancel=true});
        return w.ShowDialog()==true;
    }
    void ClientPage(int n){
        if(n==0){
            if(pins.Count==0&&(!preview||emptyPreview))Note("Add a server to begin your journey in Agon.");
            foreach(var key in emptyPreview?Array.Empty<string>():preview?new[]{"Agon Highlands","Moonrise","West Reach"}:pins.Keys.ToArray()){
                var card=new Button{HorizontalContentAlignment=HorizontalAlignment.Left,Padding=new Thickness(18,13,18,13)};
                var line=new TextBlock{TextWrapping=TextWrapping.Wrap,Text=key+"    Checking…"};
                card.Content=line;body.Children.Add(card);
                void Update(Reply info,long ms){
                    line.Foreground=StyleBook.Ink(info.Status=="Online"?"#9DE5BF":"#F7BE9C");
                    line.Text="●   "+(string.IsNullOrEmpty(info.ServerName)?key:info.ServerName)+"\n     "+(info.Status=="Online"?ms+" ms     "+info.Online+(info.Limit>0?" / "+info.Limit:"")+(info.Online==1?" player":" players"):info.Status);
                }
                if(preview)Update(new(key=="West Reach"?"Offline":"Online",ServerName:key,Online:key=="Moonrise"?6:23,Limit:64),key=="Moonrise"?92:33);
                else{
                    int colon=key.LastIndexOf(':');
                    var fingerprint=pins[key];
                    var lifetime=refresh!.Token;
                    _=Dispatcher.InvokeAsync(()=>ServerRefresh.Watch(ct=>Gateway.Send(key[..colon],int.Parse(key[(colon+1)..]),
                        new("status"),h=>fingerprint==h,cancellation:ct),Update,lifetime));
                    card.Click+=(_,_)=>{selected=key;host.Text=key[..colon];port.Text=key[(colon+1)..];account="";LoadLogin(key);Page(1);};
                }
            }
            Row(("Add server",()=>{
                var addr=new TextBox();var number=new TextBox{Text="49570"};
                if(!Dialog("Add server",("Address or DNS name",addr),("Port",number)))return;
                if(string.IsNullOrWhiteSpace(addr.Text)||!int.TryParse(number.Text,out int num)||num<1||num>65535){status.Text="Enter a server address and valid port.";return;}
                host.Text=addr.Text.Trim();port.Text=number.Text;Send("status");
            }));
        }else if(n==1||n==2){
            Note(selected);Field("Account name",name);Field("Password",password);
            if(n==1){Note("Passwords must be 10–128 characters long.");body.Children.Add(remember);}
            else Note("Use 3–24 letters, digits or underscores and a password of 10–128 characters.");
            Row((n==1?"Sign in":"Create account",()=>Send(n==1?"login":"register")),("Forget server",()=>{
                if(MessageBox.Show("Remove the saved address and fingerprint?","Forget server",MessageBoxButton.YesNo)!=MessageBoxResult.Yes)return;
                File.Delete(Vault(selected));pins.Remove(selected);RefreshList();selected="";session="";Page(0);
            }));
        }else if(n==3){
            Note(account,23);Note(selected);Field("Character",characters);
            var play=new Button{Content="Play",FontSize=25,Padding=new Thickness(18),Background=Brushes.Wheat,Foreground=Background,Margin=new Thickness(0,22,0,12)};
            play.Click+=(_,_)=>Send("play");body.Children.Add(play);
            Row(("Sign out",()=>Send("logout")));
        }else{
            Field("Resolution",resolution);body.Children.Add(fullscreen);
            Row(("Game folder",()=>{
                var dialog=new Microsoft.Win32.OpenFolderDialog();
                if(dialog.ShowDialog()==true&&File.Exists(Path.Combine(dialog.FolderName,"client","darkfall.exe")))clientRoot=dialog.FolderName;
            }),("Save display",()=>{File.WriteAllText(Path.Combine(folder,"display.json"),JsonSerializer.Serialize(new Display(clientRoot,resolution.SelectedIndex,fullscreen.IsChecked==true)));status.Text="Settings saved.";}),("Verify files",Verify));
            if(account!=""){Field("Current password",password);Field("New password",next);Row(("Change password",()=>Send("change")));}
        }
    }
    bool emptyPreview;
    public void Sample(int n){
        emptyPreview=!hosting&&n==5;if(emptyPreview)n=0;
        if(!hosting){selected=n==0?"":"Agon Highlands";account=n==3?"Wayfarer":"";}
        Page(n);
    }
}
