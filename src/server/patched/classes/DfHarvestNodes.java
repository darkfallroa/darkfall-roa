// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import dfhost.HostBridge;
import dfhost.proxy.Roa64HarvestNodes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import spenefett.util.SFGUID;

public final class DfHarvestNodes {
    private static final Map<String, Node> nodes = new HashMap<String, Node>();
    private static final Map<Long, Watch> watches = new HashMap<Long, Watch>();
    private static int reports;

    public static boolean active() {
        return "roa64".equals(System.getProperty("dfhost.clientProfile"));
    }

    private static String key(SFGUID sFGUID, int n) {
        return sFGUID.getObjectSpaceGUID() + ":" + sFGUID.getObjectGUID() + ":" + n;
    }

    private static Node node(SFGUID sFGUID, int n) {
        if (lji.KW((int)n) == null) {
            throw new IllegalArgumentException("Not a harvestable node");
        }
        String string = DfHarvestNodes.key(sFGUID, n);
        Node node = nodes.get(string);
        if (node == null) {
            node = new Node(n == lft.lfo ? 500 : 100);
            nodes.put(string, node);
        }
        node.refresh(System.currentTimeMillis());
        return node;
    }

    public static boolean consume(SFGUID sFGUID, int n) {
        Node node = DfHarvestNodes.node(sFGUID, n);
        boolean bl = node.take(System.currentTimeMillis());
        String string = DfHarvestNodes.key(sFGUID, n);
        Iterator<Map.Entry<Long, Watch>> iterator = watches.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<Long, Watch> entry = iterator.next();
            Watch watch = entry.getValue();
            if (watch.until < System.currentTimeMillis()) {
                iterator.remove();
                continue;
            }
            if (!watch.key.equals(string) || DfHarvestNodes.reply(watch.from, entry.getKey(), node)) continue;
            iterator.remove();
        }
        return bl;
    }

    public static void handle(long l, long l2, byte[] byArray) throws Exception {
        if (byArray.length != 16) {
            throw new IllegalArgumentException("Invalid node relay frame");
        }
        ByteBuffer byteBuffer = ByteBuffer.wrap(byArray).order(ByteOrder.LITTLE_ENDIAN);
        int n = byteBuffer.getInt();
        SFGUID sFGUID = new SFGUID(byteBuffer.getLong());
        int n2 = byteBuffer.getInt();
        if (n == 1960) {
            watches.remove(l);
            return;
        }
        if (n != 1959) {
            return;
        }
        Node node = DfHarvestNodes.node(sFGUID, n2);
        if (watches.size() >= 4096 && !watches.containsKey(l)) {
            return;
        }
        watches.put(l, new Watch(DfHarvestNodes.key(sFGUID, n2), l2));
        DfHarvestNodes.reply(l2, l, node);
        if (reports++ < 8) {
            HostBridge.hostLog("harvesting: node initial state " + node.current + " / " + node.maximum);
        }
    }

    private static boolean reply(long l, long l2, Node node) {
        return HostBridge.routerIfAny() != null && HostBridge.routerIfAny().sendFrame(1926, l, l2, Roa64HarvestNodes.counts(node.current, node.maximum));
    }

    private DfHarvestNodes() {
    }

    static final class Node {
        final int maximum;
        int current;
        long depleted;
        long lastRecovery;

        Node(int n) {
            this.maximum = n;
            this.current = n;
        }

        void refresh(long l) {
            if (this.current == 0) {
                if (l - this.depleted >= 10500000L) {
                    this.current = this.maximum;
                    this.lastRecovery = l;
                }
                return;
            }
            if (this.lastRecovery > 0L && l - this.lastRecovery >= 600000L) {
                long l2 = (l - this.lastRecovery) / 600000L;
                this.current = (int)Math.min((long)this.maximum, (long)this.current + l2);
                this.lastRecovery += l2 * 600000L;
            }
        }

        boolean take(long l) {
            this.refresh(l);
            if (this.current == 0) {
                return false;
            }
            if (--this.current == 0) {
                this.depleted = l;
            }
            this.lastRecovery = l;
            return true;
        }
    }

    private static final class Watch {
        final String key;
        final long from;
        final long until;

        Watch(String string, long l) {
            this.key = string;
            this.from = l;
            this.until = System.currentTimeMillis() + 600000L;
        }
    }
}

