package dfhost.cluster;

import dfhost.frontend.Guid;
import dfhost.frontend.ClientSession;
import dfhost.net.Record;
import dfhost.services.ArrowReplay;
import dfhost.services.CastMotion;


public final class RayViewTiming {
    public static final int SKILL_STATE = 474;
    public static final int MAX_VIEW_MS = 120;
    private static final int PRESENT = 0x80;
    private static final int LONG_TIMING = 0x40;
    private static final int LONG_STEP_MS = 12;

    private RayViewTiming() { }

    public static int flags(long measuredRttMs) {
        return measuredRttMs <= 0 ? 0 : PRESENT | (int)Math.min(MAX_VIEW_MS, measuredRttMs);
    }

    public static int outboundFlags(boolean roa64, ClientSession session, Record record) {
        if (!roa64 || record.type != SKILL_STATE || session.state != ClientSession.State.CONNECTED
                || !belongsTo(record.src, record.dst, session.nodeId, session.characterId, session.serverNode)) return 0;
        long rtt = session.conn.stats().stabilizedRttMs();
        return ArrowReplay.ENABLED ? arrowFlags(rtt) : flags(rtt);
    }

    static int arrowFlags(long rtt) {
        if (rtt <= MAX_VIEW_MS) return flags(rtt);
        return LONG_TIMING | (int)((Math.min(rtt, ArrowReplay.MAX_RTT_MS) + LONG_STEP_MS - 1) / LONG_STEP_MS);
    }

    public static boolean belongsTo(long src, long dst, int clientNode, int character, int gameNode) {
        return Guid.isClientNode(clientNode) && character >= 50000 && character < 1100000
                && gameNode >= 300 && gameNode < 400
                && Guid.node(src) == clientNode && Guid.os(src) == character
                && Guid.node(dst) == gameNode && Guid.os(dst) == character;
    }

    public static int ingressRtt(NodeLink.Frame frame, int peer, int frontend, int ownNode) {
        return Math.min(MAX_VIEW_MS, ingressTiming(frame, peer, frontend, ownNode));
    }

    private static int ingressTiming(NodeLink.Frame frame, int peer, int frontend, int ownNode) {
        if (frame.proxyId != SKILL_STATE || peer != frontend ||
                !belongsTo(frame.src, frame.dst, Guid.node(frame.src), Guid.os(frame.src), ownNode)) return 0;
        if (ArrowReplay.ENABLED && (frame.flags & 0xc0) == LONG_TIMING) {
            int extended = (frame.flags & 0x3f) * LONG_STEP_MS;
            return extended > MAX_VIEW_MS && extended <= ArrowReplay.MAX_RTT_MS ? extended : 0;
        }
        int rtt = frame.flags & 0x7f;
        return (frame.flags & PRESENT) != 0 && rtt <= MAX_VIEW_MS ? rtt : 0;
    }

    public static void annotate(Object message, boolean roa64, NodeLink.Frame frame, Integer peer, int frontend, int ownNode) {
        annotate(message, roa64, frame, peer, frontend, ownNode, 0);
    }

    public static void annotate(Object message, boolean roa64, NodeLink.Frame frame, Integer peer, int frontend, int ownNode,
                                int arrowViewMs) {
        if (!roa64 || frame.flags == 0 || peer == null) return;
        int rtt = ingressTiming(frame, peer.intValue(), frontend, ownNode);
        if (rtt != 0) {
            CastMotion.noteIngress(message, rtt);
            if (ArrowReplay.ENABLED) ArrowReplay.noteIngress(message, rtt, arrowViewMs);
        }
    }
}
