global using System.IO;
global using System.Security.Cryptography;
using System.Net.Http;
using System.Text.Json;
using System.Windows;
using Microsoft.Win32;
record Part(string name,long size,string hash);
record Release(string role,string url,Part[] parts,bool branding=false);
static class Setup {
#if Server
 const string Role="Server";
#elif Client
 const string Role="Client";
#else
#error Choose Client or Server
#endif
 sealed class AssemblyWriter : IDisposable {
  readonly FileStream output;
  readonly Queue<(long from,long until,byte[] bytes)> edits=new();
  long position;
  public AssemblyWriter(string path,bool branding){
   if(branding){
    using var resource=typeof(Setup).Assembly.GetManifestResourceStream("branding.delta")??throw new InvalidDataException("Use the matching setup.");
    using var reader=new BinaryReader(new System.IO.Compression.GZipStream(resource,System.IO.Compression.CompressionMode.Decompress));
    for(int i=0;i<2;i++)edits.Enqueue((reader.ReadInt64(),reader.ReadInt64(),reader.ReadBytes(reader.ReadInt32())));
   }
   output=new FileStream(path,FileMode.CreateNew);
  }
  public void Write(byte[] data,int offset,int length){
   while(length>0){
    int count=length;
    if(edits.TryPeek(out var edit)){
     if(position<edit.from)count=(int)Math.Min(length,edit.from-position);
     else{
      count=(int)Math.Min(length,edit.until-position);
      if(position+count==edit.until){output.Write(edit.bytes);edits.Dequeue();}
      offset+=count;length-=count;position+=count;continue;
     }
    }
    output.Write(data,offset,count);position+=count;offset+=count;length-=count;
   }
  }
  public void Complete(){if(edits.Count!=0)throw new InvalidDataException("Incomplete package.");}
  public void Dispose()=>output.Dispose();
 }
 static string Title=>"Darkfall Roa "+Role;
 static string Key=>@"Software\Microsoft\Windows\CurrentVersion\Uninstall\DarkfallRoa"+Role;
 static string Cache=>Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.LocalApplicationData),"Darkfall Roa Setup",Role);
 static readonly string Tag=System.Reflection.Assembly.GetExecutingAssembly()
  .GetCustomAttributes(typeof(System.Reflection.AssemblyMetadataAttribute),false)
  .Cast<System.Reflection.AssemblyMetadataAttribute>().Single(x=>x.Key=="ReleaseTag").Value!;
 static string Releases="https://github.com/darkfallroa/darkfall-roa/releases/";
 static async Task<HttpResponseMessage> Fetch(HttpClient http,string name,long offset,CancellationToken ct){
  foreach(string path in new[]{"download/"+Uri.EscapeDataString(Tag)+"/","latest/download/"}){
   using var req=new HttpRequestMessage(HttpMethod.Get,Releases+path+name);
   if(offset>0)req.Headers.Range=new(offset,null);
   var res=await http.SendAsync(req,HttpCompletionOption.ResponseHeadersRead,ct);
   if(res.StatusCode==System.Net.HttpStatusCode.NotFound){res.Dispose();continue;}
   if(!res.IsSuccessStatusCode){res.Dispose();throw new IOException(name+" HTTP "+(int)res.StatusCode);}
   return res;
  }
  throw new IOException(name+" unavailable on both releases.");
 }
 static async Task<int> Install(string root,bool repair,Action<string> status,CancellationToken ct,Func<bool> paused){
  var dir=AppContext.BaseDirectory;
  using var http=new HttpClient();
  string manifest=Path.Combine(dir,Role+".json");
  Release? cfg;
  if(File.Exists(manifest))cfg=JsonSerializer.Deserialize<Release>(File.ReadAllBytes(manifest));
  else{
   status("Fetching "+Role+".json");
   using var reply=await Fetch(http,Role+".json",0,ct);
   cfg=JsonSerializer.Deserialize<Release>(await reply.Content.ReadAsByteArrayAsync(ct));
  }
  if(cfg==null||cfg.role!=Role||cfg.parts.Length==0)throw new InvalidDataException();
  long remaining=cfg.parts.Where(x=>!File.Exists(Path.Combine(dir,x.name))).Sum(x=>x.size);
  async Task Ready(){
   ct.ThrowIfCancellationRequested();
   while(paused())await Task.Delay(200,ct);
  }
  Directory.CreateDirectory(root);
  var bundle=Path.Combine(root,".setup-"+Guid.NewGuid()+".zip");
  try{
   using(var output=new AssemblyWriter(bundle,cfg.branding)){
    int i=0;
    foreach(var part in cfg.parts){
     if(part.name!=$"DarkfallRoa-{Role}-RC17.part{++i:00}.bin"||part.size<=0||part.size>=2147483648L)throw new InvalidDataException();
     var file=Path.Combine(dir,part.name);
     var tmp=file+".partial";
     if(!File.Exists(file)){
      try{
      long pos=File.Exists(tmp)?new FileInfo(tmp).Length:0;
      if(pos<part.size){
       await Ready();
       status("Requesting "+part.name);
       using var res=await Fetch(http,part.name,pos,ct);
       if(res.StatusCode==System.Net.HttpStatusCode.PartialContent){
        if(res.Content.Headers.ContentRange?.From!=pos)throw new InvalidDataException();
       }else pos=0;
       using var src=await res.Content.ReadAsStreamAsync();
       using var dst=new FileStream(tmp,pos==0?FileMode.Create:FileMode.Append);
       remaining-=pos;
       long start=pos;
       var watch=System.Diagnostics.Stopwatch.StartNew();
       long next=0;
       byte[] block=new byte[1048576];
       int n;
       while(true){
        watch.Stop();await Ready();watch.Start();
        n=await src.ReadAsync(block,ct);if(n==0)break;
        pos+=n;if(pos>part.size)throw new InvalidDataException();
        dst.Write(block,0,n);remaining-=n;
        if(watch.ElapsedMilliseconds>=next){
         next=watch.ElapsedMilliseconds+300;
         double speed=(pos-start)/Math.Max(.01,watch.Elapsed.TotalSeconds);
         status($"{part.name}  {100*pos/part.size}%  {speed/1e6:F1} MB/s  {remaining/1e6:F0} MB left  {remaining/speed/60:F1} min");
        }
       }
       if(pos!=part.size)throw new EndOfStreamException();
      }
      }catch(Exception ex) when(ex is not OperationCanceledException){
       throw new IOException(part.name+" failed. "+ex.Message,ex);
      }
     }
     status($"Verifying part {i} of {cfg.parts.Length}");
     bool local=File.Exists(file);
     bool valid;
     using(var input=File.OpenRead(local?file:tmp)){
      using var sha=IncrementalHash.CreateHash(HashAlgorithmName.SHA256);
      byte[] buf=new byte[4194304];int n;
      while((n=input.Read(buf))>0){await Ready();sha.AppendData(buf,0,n);output.Write(buf,0,n);}
      valid=input.Length==part.size&&Convert.ToHexString(sha.GetHashAndReset()).Equals(part.hash,StringComparison.OrdinalIgnoreCase);
     }
     if(!valid){if(!local)File.Delete(tmp);throw new IOException("Checksum failed for "+part.name);}
     if(!local)File.Move(tmp,file);
    }
    output.Complete();
   }
   using(var z=System.IO.Compression.ZipFile.OpenRead(bundle)){
    if((z.GetEntry("server.mode")!=null)!=(Role=="Server")||z.Entries.Any(x=>x.FullName.StartsWith(Role=="Client"?"runtime/":"client/",StringComparison.OrdinalIgnoreCase)))throw new InvalidDataException();
   }
   status("Installing verified files...");
   return Distribution.Check(root,bundle,!repair,false,bundle);
  }finally{File.Delete(bundle);}
 }
 static void Register(string root,bool remove){
  var exe=Path.Combine(Cache,"Uninstall.exe");
  if(remove){Registry.CurrentUser.DeleteSubKeyTree(Key,false);return;}
  Directory.CreateDirectory(Cache);
  File.Copy(Environment.ProcessPath!,exe,true);
  using var k=Registry.CurrentUser.CreateSubKey(Key);
  k.SetValue("DisplayName",Title);k.SetValue("InstallLocation",root);
  k.SetValue("DisplayIcon",Path.Combine(root,"Darkfall Roa.exe"));
  k.SetValue("UninstallString",$"\"{exe}\" --remove \"{root}\"");
 }
 [STAThread]static int Main(string[] args){
  try{
   if(args.Length==3&&args[0]=="--parts-test"){
    var test=new Uri(args[2]);if(!test.IsLoopback||test.Scheme!="http")return 2;
    Releases=test.AbsoluteUri;
    args=args[..2];
   }
   if(args.Length==2){
    if(args[0]=="--remove-test" && File.Exists(Path.Combine(args[1],"server.mode"))!=(Role=="Server"))return 2;
    string target=Path.GetFullPath(args[1]);
    if(args[0]=="--parts-test")return Install(target,false,_=>{},CancellationToken.None,()=>false).GetAwaiter().GetResult();
    if(args[0]=="--remove-test")return Distribution.Uninstall(target,false);
   }
   if(args.Length>=2 && args[0]=="--uninstall-test")return Distribution.Uninstall(Path.GetFullPath(args[1]),args.Contains("--keep"));
   if(args.SequenceEqual(new[]{"--maintenance-test"}))return Distribution.MaintenanceProof();
   var app=new Application();
   var win=Distribution.Wizard(Title,Role=="Server",Install,Register,args.Length==2&&args[0]=="--remove"?args[1]:null);
   if(args.SequenceEqual(new[]{"--icon-test"})){Distribution.CaptureIcon(win,Role+"-setup");return 0;}
   return app.Run(win);
  }catch(Exception ex){if(args.Length==0)MessageBox.Show(ex.Message);return 1;}
 }
}
