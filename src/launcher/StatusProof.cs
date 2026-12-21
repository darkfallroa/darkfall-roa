using System.Net;
using System.Text.Json;
using System.Windows.Controls;
using System.Windows.Threading;

sealed partial class ConsoleWindow
{
    public static int StatusProof()
    {
        var root=Directory.CreateTempSubdirectory("Status proof ");
        try{
            using var db=new Accounts(":memory:");
            const int port=49574;
            string endpoint=IPAddress.Loopback+":"+port;
            using(var initial=new Gateway(db,root.FullName,port,false))
                File.WriteAllText(Path.Combine(root.FullName,"servers.json"),
                    JsonSerializer.Serialize(new Dictionary<string,string>{{endpoint,initial.Fingerprint}}));
            var window=new ConsoleWindow(false,false,root.FullName);
            TextBlock RowText()=>window.body.Children.OfType<Button>().Select(b=>b.Content).OfType<TextBlock>().Single();
            var line=RowText();
            var frame=new DispatcherFrame();
            int result=1;
            async Task Run(){
                try{
                    async Task Until(Func<bool> done){
                        for(int n=0;n<100;n++){
                            if(done())return;
                            await Task.Delay(100);
                        }
                        throw new TimeoutException();
                    }
                    await Until(()=>line.Text.Contains("Offline"));
                    using var live=new Gateway(db,root.FullName,port,false){ServerName="Sample world",Population=2,PlayerLimit=24};
                    for(int i=0;i<24;i++)if(!live.TryAdmitPlayer())throw new InvalidOperationException();
                    if(live.TryAdmitPlayer())throw new InvalidOperationException();
                    for(int i=0;i<24;i++)live.LeavePlayer();
                    bool Online()=>line.Text.Contains("Sample world")&&line.Text.Contains("ms")&&line.Text.Contains("2 / 24 players");
                    await Until(Online);
                    var old=window.refresh!.Token;
                    window.Navigate(4);
                    if(!old.IsCancellationRequested)return;
                    window.Navigate(0);
                    line=RowText();
                    await Until(Online);
                    result=0;
                }finally{frame.Continue=false;}
            }
            var pending=window.Dispatcher.InvokeAsync(Run).Task.Unwrap();
            Dispatcher.PushFrame(frame);
            window.Close();
            pending.GetAwaiter().GetResult();
            return result;
        }finally{root.Delete(true);}
    }
}

