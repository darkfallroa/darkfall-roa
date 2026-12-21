using System.Diagnostics;

static class ServerRefresh
{
    public static async Task Watch(Func<CancellationToken,Task<Reply>> probe, Action<Reply,long> render,
        CancellationToken page, int interval=4000, int timeout=3000)
    {
        while(!page.IsCancellationRequested)
        {
            var watch=Stopwatch.StartNew();
            Reply state;
            using(var deadline=CancellationTokenSource.CreateLinkedTokenSource(page))
            {
                deadline.CancelAfter(timeout);
                try { state=await probe(deadline.Token).WaitAsync(deadline.Token); }
                catch(OperationCanceledException) when(page.IsCancellationRequested){return;}
                catch { state=new("Offline"); }
            }
            if(page.IsCancellationRequested)return;
            render(state,watch.ElapsedMilliseconds);
            try { await Task.Delay(interval,page); }
            catch(OperationCanceledException){return;}
        }
    }
}
