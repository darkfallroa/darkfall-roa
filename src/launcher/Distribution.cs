using System.IO.Compression;
using System.Text.Json;
using System.Windows;
using System.Windows.Controls;
using Microsoft.Win32;
using System.Runtime.InteropServices;

static class Distribution
{
    public static void CaptureIcon(Window window,string name){
        var encoder=new System.Windows.Media.Imaging.PngBitmapEncoder();
        encoder.Frames.Add(System.Windows.Media.Imaging.BitmapFrame.Create((System.Windows.Media.Imaging.BitmapSource)window.Icon));
        using var file=File.Create(name+".png");
        encoder.Save(file);
        window.Close();
    }
    static void RemoveGenerated(string root,string key)
    {
        var path=Target(root,key);
        if(File.Exists(path)){File.Delete(path);return;}
        if(!Directory.Exists(path))return;
        if(File.GetAttributes(path).HasFlag(FileAttributes.ReparsePoint))throw new IOException();
        foreach(var entry in Directory.GetFileSystemEntries(path))
            RemoveGenerated(root,Path.GetRelativePath(root,entry));
        Directory.Delete(path);
    }
    public static int Uninstall(string root,bool keep,bool profile=false){
        bool host=File.Exists(Target(root,"server.mode"));
        if(host){
            if(!File.Exists(Target(root,"files.json"))||!File.Exists(Target(root,"runtime/test1048.jar")))throw new IOException();
            foreach(var name in new[]{"logs","run","simulator.db","simulator.db-wal","simulator.db-shm"})
                RemoveGenerated(root,"runtime/"+name);
            if(!keep){
                RemoveGenerated(root,"runtime/state");
                if(profile){
                    string home=Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.LocalApplicationData),"Darkfall Roa");
                    foreach(var name in new[]{"accounts.db","accounts.db-shm","accounts.db-wal","Backups","host.json","identity.pfx"})
                        RemoveGenerated(home,name);
                }
            }
        }
        return Check(root,null,false,true);
    }
    static string Target(string root, string key)
    {
        var full = Path.GetFullPath(key, root);
        if (key.Contains(':') || Path.IsPathRooted(key) || !full.StartsWith(Path.TrimEndingDirectorySeparator(root) + Path.DirectorySeparatorChar, StringComparison.OrdinalIgnoreCase)) throw new IOException();
        for (var d = new FileInfo(full).Directory; d != null; d = d.Parent)
            if (d.Exists && d.Attributes.HasFlag(FileAttributes.ReparsePoint)) throw new IOException();
        if (File.Exists(full) && File.GetAttributes(full).HasFlag(FileAttributes.ReparsePoint)) throw new IOException();
        return full;
    }
    static string Sum(string path)
    {
        using var f = File.OpenRead(path);
        return Convert.ToHexString(SHA256.HashData(f));
    }
    public static int Check(string root, string? archive, bool install = false, bool uninstall = false,string? building=null)
    {
        using var zip = archive == null ? null : ZipFile.OpenRead(archive);
        string manifest = Target(root, "files.json");
        if (install)
        {
            if (Directory.Exists(root) && Directory.EnumerateFileSystemEntries(root).Any(x=>x!=building)) throw new IOException("Select an empty folder.");
            Directory.CreateDirectory(root);
            zip!.GetEntry("files.json")!.ExtractToFile(manifest);
        }
        var files = JsonSerializer.Deserialize<Dictionary<string, string>>(File.ReadAllBytes(manifest))!;
        int problems = 0;
        foreach (var (key, hash) in files)
        {
            var target = Target(root, key);
            bool matches = File.Exists(target) && Sum(target) == hash;
            if (uninstall)
            {
                if (matches) File.Delete(target);
                else if (File.Exists(target)) problems++;
                continue;
            }
            if (matches) continue;
            if (zip == null) { problems++; continue; }
            Directory.CreateDirectory(Path.GetDirectoryName(target)!);
            var tmp = target + "." + Guid.NewGuid().ToString("N");
            try
            {
                zip.GetEntry(key)!.ExtractToFile(tmp);
                if (Sum(tmp) != hash) throw new InvalidDataException();
                File.Move(tmp, target, true);
            }
            finally { File.Delete(tmp); }
        }
        if (uninstall){
            File.Delete(manifest);
            var parents=new HashSet<string>(StringComparer.OrdinalIgnoreCase);
            foreach(var key in files.Keys){
                var parent=Path.GetDirectoryName(Target(root,key));
                while(parent!=null&&!string.Equals(root,parent,StringComparison.OrdinalIgnoreCase)&&parent.Length>root.Length){
                    parents.Add(parent);parent=Path.GetDirectoryName(parent);
                }
            }
            foreach(var dir in parents.OrderByDescending(s=>s.Length))
                if(Directory.Exists(dir)&&!Directory.EnumerateFileSystemEntries(dir).Any())Directory.Delete(dir);
        }
        return problems;
    }
    static void Shortcut(string root,string desktop,string mode,bool enabled){
        var exe=Target(root,"Darkfall Roa.exe");
        string role=File.Exists(Path.Combine(root,"server.mode"))?"Server":"Client";
        if(mode=="Uninstall"){
            foreach(var kind in new[]{"Server","Client"}){
                string existing=Path.Combine(desktop,"Darkfall Roa "+kind+".lnk");
                if(!File.Exists(existing))continue;
                dynamic shell=Activator.CreateInstance(Type.GetTypeFromProgID("WScript.Shell")!)!;
                if(shell.CreateShortcut(existing).TargetPath==exe)File.Delete(existing);
            }
        }else if(mode=="Install"&&enabled){
            string path=Path.Combine(desktop,"Darkfall Roa "+role+".lnk");
            if(File.Exists(path))return;
            dynamic shell=Activator.CreateInstance(Type.GetTypeFromProgID("WScript.Shell")!)!;
            dynamic entry=shell.CreateShortcut(path);
            entry.IconLocation=exe+",0";entry.TargetPath=exe;entry.WorkingDirectory=root;entry.Save();
            if(shell.CreateShortcut(path).TargetPath!=exe)throw new IOException();
        }
    }
    public static int MaintenanceProof(){
        var dir=Directory.CreateTempSubdirectory("Setup proof ");
        try{
            string root=Path.Combine(dir.FullName,"Game folder");
            string bundle=Path.Combine(dir.FullName,"sample.zip");
            using(var zip=ZipFile.Open(bundle,ZipArchiveMode.Create)){
                byte[] data="Sample"u8.ToArray();
                using(var output=zip.CreateEntry("Darkfall Roa.exe").Open())output.Write(data);
                using var manifest=zip.CreateEntry("files.json").Open();
                JsonSerializer.Serialize(manifest,new Dictionary<string,string>{{"Darkfall Roa.exe",Convert.ToHexString(SHA256.HashData(data))}});
            }
            if(Check(root,bundle,true)!=0)return 1;
            Shortcut(root,dir.FullName,"Install",true);
            File.WriteAllText(Path.Combine(root,"Darkfall Roa.exe"),"changed");
            if(Check(root,bundle)!=0||Check(root,null)!=0)return 2;
            File.WriteAllText(Path.Combine(root,"keep.txt"),"sample");
            if(Check(root,null,false,true)!=0)return 3;
            Shortcut(root,dir.FullName,"Uninstall",false);
            return Directory.GetFiles(dir.FullName,"*.lnk").Length==0&&Directory.GetFiles(root).Length==1&&File.Exists(Path.Combine(root,"keep.txt"))?0:4;
        }finally{dir.Delete(true);}
    }
    public static Window Wizard(string title="Darkfall Roa",bool server=false,Func<string,bool,Action<string>,CancellationToken,Func<bool>,Task<int>>? parts=null,Action<string,bool>? register=null,string? remove=null)
    {
        var box = new StackPanel { Margin = new Thickness(28) };
        var win = new Window { Content = box, Width = 580, Height = 545, Title = title+" Setup", FontSize = 15 };
        var path = new TextBox { Text = remove??Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.LocalApplicationData), "Programs", server?title:"Darkfall Roa"), Padding = new Thickness(6) };
        var browse = new Button { Content = "Choose folder...", Margin = new Thickness(0, 10, 0, 12) };
        browse.Click += (_, _) => { var dlg = new OpenFolderDialog(); if (dlg.ShowDialog() == true) path.Text = dlg.FolderName; };
        var link = new CheckBox { Content = "Create a desktop shortcut", IsChecked = true };
        var text = new TextBlock { TextWrapping = TextWrapping.Wrap, Margin = new Thickness(0, 12, 0, 0) };
        System.Windows.Media.Imaging.BitmapImage LoadArt(string name){
            using var stream=typeof(Distribution).Assembly.GetManifestResourceStream(name)??throw new InvalidDataException(name);
            var image=new System.Windows.Media.Imaging.BitmapImage();
            image.BeginInit();image.CacheOption=System.Windows.Media.Imaging.BitmapCacheOption.OnLoad;
            image.StreamSource=stream;image.EndInit();image.Freeze();return image;
        }
        win.Icon=LoadArt("icon.png");
        var header=new Grid{Height=155,Margin=new Thickness(0,0,0,14)};
        header.Background=new System.Windows.Media.ImageBrush(LoadArt("title-art.png")){
            Stretch=System.Windows.Media.Stretch.UniformToFill,AlignmentY=System.Windows.Media.AlignmentY.Center};
        header.Children.Add(new TextBlock{Text=title+" Setup",FontSize=23,Padding=new Thickness(12,5,12,5),
            VerticalAlignment=VerticalAlignment.Bottom,Foreground=System.Windows.Media.Brushes.White,
            Background=new System.Windows.Media.SolidColorBrush(System.Windows.Media.Color.FromArgb(176,12,9,14))});
        box.Children.Add(header);
        box.Children.Add(path); box.Children.Add(browse); box.Children.Add(link);
        var row = new WrapPanel(); box.Children.Add(row); box.Children.Add(text);
        if(remove!=null){path.IsReadOnly=true;browse.IsEnabled=false;link.Visibility=Visibility.Collapsed;}
        CancellationTokenSource? stop=null;
        int paused=0;
        var pause=new Button{Content="Pause",Width=90};
        var cancel=new Button{Content="Cancel",Width=90};
        var controls=new WrapPanel{Visibility=Visibility.Collapsed};
        controls.Children.Add(pause);controls.Children.Add(cancel);box.Children.Add(controls);
        pause.Click+=(_,_)=>{Interlocked.Exchange(ref paused,1-paused);pause.Content=paused==1?"Resume":"Pause";};
        cancel.Click+=(_,_)=>stop?.Cancel();
        win.Closing+=(_,e)=>{if(stop!=null){stop.Cancel();e.Cancel=true;}};
        foreach (string mode in remove!=null?new[]{"Uninstall"}:new[] { "Install", "Repair", "Uninstall" })
        {
            var btn = new Button { Content = mode, Padding = new Thickness(14, 6, 14, 6), Margin = new Thickness(0, 16, 8, 0) };
            row.Children.Add(btn);
            btn.Click += async (_, _) =>
            {
                bool keep=true;
                if(mode=="Uninstall"){
                    if(MessageBox.Show("Remove this installation? Close all running components first.","Darkfall Roa",MessageBoxButton.YesNo)!=MessageBoxResult.Yes)return;
                    if(File.Exists(Path.Combine(path.Text,"server.mode"))){
                        var choice=MessageBox.Show("Keep worlds, accounts and backups? No permanently deletes this world and the shared server profile for this Windows user, including backups for other installations. Logs and temporary files will be removed.","Darkfall Roa",MessageBoxButton.YesNoCancel,MessageBoxImage.Warning,MessageBoxResult.Yes);
                        if(choice==MessageBoxResult.Cancel)return;
                        keep=choice==MessageBoxResult.Yes;
                    }
                }
                row.IsEnabled=browse.IsEnabled=path.IsEnabled=false;
                stop=new CancellationTokenSource();paused=0;pause.Content="Pause";
                if(parts!=null&&mode!="Uninstall")controls.Visibility=Visibility.Visible; text.Text = "Checking files...";
                try
                {
                    var root = Path.GetFullPath(path.Text);
                    var zip = Path.Combine(AppContext.BaseDirectory, "payload.zip");
                    if (mode != "Install" && !File.Exists(Path.Combine(root, "files.json"))) throw new IOException();
                    if(parts!=null&&mode!="Install"&&File.Exists(Path.Combine(root,"server.mode"))!=server)throw new IOException("Choose the matching installation.");
                    var progress=new Progress<string>(s=>{if(stop!=null){text.Text=s;if(s.StartsWith("Installing"))controls.Visibility=Visibility.Collapsed;}});
                    int n = parts!=null&&mode!="Uninstall"?await Task.Run(()=>parts(root,mode=="Repair",((IProgress<string>)progress).Report,stop.Token,()=>Volatile.Read(ref paused)!=0)):await Task.Run(() => mode=="Uninstall"?Uninstall(root,keep,true):Check(root,zip,mode=="Install"));
                    Shortcut(root,Environment.GetFolderPath(Environment.SpecialFolder.DesktopDirectory),mode,link.IsChecked==true);
                    if(register!=null){
                        Shortcut(root,Environment.GetFolderPath(Environment.SpecialFolder.Programs),mode,true);
                        register(root,mode=="Uninstall");
                    }
                    text.Text = mode + " complete. Files retained due to changes: " + n;
                }
                catch(OperationCanceledException){text.Text="Cancelled. Retry to resume.";btn.Content="Retry "+mode;}
                catch(Exception ex){text.Text=ex.Message;btn.Content="Retry "+mode;}
                finally { stop.Dispose();stop=null;controls.Visibility=Visibility.Collapsed;row.IsEnabled=browse.IsEnabled=path.IsEnabled=true; }
            };
        }
        return win;
    }
}
