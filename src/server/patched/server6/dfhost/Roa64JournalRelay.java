package dfhost;

import dfhost.cluster.NodeLink;
import dfhost.proxy.Roa64Journal;
import java.util.concurrent.ArrayBlockingQueue;


public final class Roa64JournalRelay {
    private static final ArrayBlockingQueue<NodeLink.Frame> queue = new ArrayBlockingQueue<NodeLink.Frame>(128);
    private static java.lang.reflect.Method handle;
    private Roa64JournalRelay() { }

    public static void offer(NodeLink.Frame frame) {
        if (!"roa64".equals(System.getProperty("dfhost.clientProfile")) || frame.payload.length > 1024) return;
        if (!queue.offer(frame)) HostBridge.hostLog("roa64: journal queue full; request refused");
    }

    public static void tick() throws Exception {
        if (!"roa64".equals(System.getProperty("dfhost.clientProfile"))) return;
        for (int i = 0; i < 16; i++) {
            NodeLink.Frame frame = queue.poll();
            if (frame == null) return;
            try {
                if (handle == null) handle = Class.forName("DfRoa64Journal").getMethod("handle", long.class, long.class, byte[].class);
                handle.invoke(null, Long.valueOf(frame.src), Long.valueOf(frame.dst), frame.payload);
            } catch (Exception error) { HostBridge.hostLog("roa64: journal request failed: " + error); }
        }
    }
}
