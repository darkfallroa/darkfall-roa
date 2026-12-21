using System.Windows;
static class Program
{
    [STAThread]
    public static int Main(string[] args)
    {
        try
        {
            if (args.Length > 0) switch (args[0])
                {
                    case "--maintenance-test": return Distribution.MaintenanceProof();
                    case "--probe": return World.Probe(args);
                    case "--icon-test":
                        Distribution.CaptureIcon(new ConsoleWindow(false,true),"launcher");
                        Distribution.CaptureIcon(new ConsoleWindow(true,true),"host");
                        return 0;
                    case "--title": TitleScreen.Render(); return 0; case "--preview": Preview.Save(); return 0;
                    case "--status-test": return ConsoleWindow.StatusProof();
                    case "--test": Proof.Run().GetAwaiter().GetResult(); return 0;
                    case "--lan-test": LanProof.Run().GetAwaiter().GetResult(); return 0;
                    case "--uninstall-test": return Distribution.Uninstall(Path.GetFullPath(args[1]),args.Contains("--keep"));
                    case "--install-test": return Distribution.Check(Path.GetFullPath(args[1]), args[2], true);
                    case "--config-test": Game.Render(Path.GetFullPath(args[1]),1280,720,false); return 0;
                    case "--verify": return Distribution.Check(Path.GetFullPath(args[1]), null);
                    case "--setup": return new Application().Run(Distribution.Wizard());
                }
            if (File.Exists(Path.Combine(AppContext.BaseDirectory, "payload.zip"))) return new Application().Run(Distribution.Wizard());
            return new Application().Run(new ConsoleWindow(args.Contains("--server") || File.Exists(Path.Combine(AppContext.BaseDirectory, "server.mode"))));
        }
        catch (Exception e)
        {
            if (args.Length == 0) MessageBox.Show("Startup failed. Check access to the installation and data folders.");
            else File.WriteAllText(Path.Combine(AppContext.BaseDirectory, "failure.txt"), e.GetType().Name + " " + e.TargetSite?.Name + " " + string.Join(" ", new System.Diagnostics.StackTrace(e).GetFrames().Select(f => f.GetMethod()?.DeclaringType?.Name)));
            return 1;
        }
    }
}
