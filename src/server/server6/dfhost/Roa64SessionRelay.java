package dfhost;


public final class Roa64SessionRelay {
    private static java.lang.reflect.Method tick;
    private static java.lang.reflect.Method allow;
    private Roa64SessionRelay() { }

    public static void tick() throws Exception {
        if (!"roa64".equals(System.getProperty("dfhost.clientProfile"))) return;
        if (tick == null) tick = Class.forName("DfRoa64BankExtension").getMethod("tick");
        tick.invoke(null);
    }

    public static boolean allow(Object value) {
        if (!"roa64".equals(System.getProperty("dfhost.clientProfile"))) return true;
        try {
            if (allow == null) allow = Class.forName("DfRoa64BankExtension").getMethod("allowOperation", Object.class);
            return ((Boolean) allow.invoke(null, value)).booleanValue();
        } catch (Exception error) {
            HostBridge.hostLog("roa64: operation guard failed closed: " + error);
            return false;
        }
    }
}
