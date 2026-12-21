package dfhost.webgate;










public final class WebGateMain {

    private WebGateMain() {
    }

    public static void main(final String[] args) throws Exception {
        Thread host = new Thread(new Runnable() {
            public void run() {
                try {
                    dfhost.Main.main(args);
                } catch (Throwable t) {
                    System.err.println("WebGateMain: host ended: " + t);
                }
            }
        }, "dfhost-main");
        host.start();
        long delay = Long.getLong("dfhost.routerDelayMs", 6000L).longValue();
        Thread.sleep(delay);
        if (host.isAlive()) {
            dfhost.cluster.Router.get();
            dfhost.HostBridge.hostLog("WebGateMain: router created early (listen " + System.getProperty("dfhost.listenPort", "-")
                    + ", peers " + System.getProperty("dfhost.peers", "-") + ")");
        }
        host.join();
    }
}
