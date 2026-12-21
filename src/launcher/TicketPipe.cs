using System.IO.Pipes;
using System.Text;
sealed class TicketPipe : IDisposable
{
    public readonly string Id = Guid.NewGuid().ToString("N");
    readonly CancellationTokenSource stop = new();
    readonly Task worker;
    public TicketPipe(Accounts accounts)
    {
        worker = Task.Run(async () =>
        {

            while (!stop.IsCancellationRequested)
            {
                using var pipe = new NamedPipeServerStream("roa-" + Id, PipeDirection.InOut, 1, PipeTransmissionMode.Byte, PipeOptions.Asynchronous | PipeOptions.CurrentUserOnly);
                await pipe.WaitForConnectionAsync(stop.Token);
                try
                {
                    using var timeout = CancellationTokenSource.CreateLinkedTokenSource(stop.Token);
                    timeout.CancelAfter(3000);
                    var buf = new byte[50];
                    for (int i = 0; i < buf.Length; i++)
                    {
                        await pipe.ReadExactlyAsync(buf.AsMemory(i, 1), timeout.Token);
                        if (buf[i] != 10) continue;
                        var account = Encoding.ASCII.GetString(buf, 0, i);
                        string ticket;
                        if (account.StartsWith('+') || account.StartsWith('?')) ticket = accounts.CharacterRequest(account);
                        else
                        {
                            ticket = accounts.Take(account);
                            if (ticket.Length > 0) ticket += ":" + accounts.Level(account);
                        }
                        await pipe.WriteAsync(Encoding.ASCII.GetBytes(ticket + "\n"), timeout.Token);
                        await pipe.ReadAsync(buf, timeout.Token);
                        break;
                    }
                }
                catch (Exception e) when (e is IOException or OperationCanceledException) { }

            }
        });
    }
    public void Dispose() { stop.Cancel(); try { worker.GetAwaiter().GetResult(); } catch (OperationCanceledException) { } stop.Dispose(); }
}
