package dfhost;










public final class Main {
    public static void main(String[] args) {
        xstreamVendorFix();
        int mode = Integer.getInteger("dfhost.mode", 9);
        HostBridge.hostLog("dfhost starting: mode=" + mode + " cwd=" + System.getProperty("user.dir")
                + " java=" + System.getProperty("java.version"));
        int rc;
        try {


            Class<?> cze = Class.forName("cze");
            Object singleton = cze.getMethod("ams").invoke(null);
            rc = (Integer) cze.getMethod("run", int.class).invoke(singleton, mode);
        } catch (Throwable t) {
            HostBridge.hostLog("FATAL: " + t);
            t.printStackTrace();
            rc = 9;
        }
        HostBridge.hostLog("dfhost exiting rc=" + rc);
        System.exit(rc);
    }












    static void xstreamVendorFix() {
        if ("false".equalsIgnoreCase(System.getProperty("dfhost.xstreamVendorFix", "true"))) {
            return;
        }
        String vendor = System.getProperty("java.vm.vendor", "");
        if (vendor.indexOf("Sun") < 0 && vendor.indexOf("IBM") < 0 && vendor.indexOf("Apple") < 0) {
            System.setProperty("java.vm.vendor", "Sun Microsystems Inc. (" + vendor + ")");
            HostBridge.hostLog("java.vm.vendor '" + vendor + "' -> '" + System.getProperty("java.vm.vendor")
                    + "' (XStream 1.2.2 Sun14ReflectionProvider for the quest files)");
        }
    }
}
