package dfhost.cluster;

import java.util.Arrays;
import dfhost.frontend.Guid;


public final class ArrowViewTiming {
    public static final int RELEASE = 0x7f23;
    public static final int MAX_DELAY_MS = 720;
    private static final int MAX_RELEASE_BYTES = 1024;

    private ArrowViewTiming() { }

    public static byte[] envelope(byte[] cast, int delayMs) {
        if (cast.length == 0 || cast.length > MAX_RELEASE_BYTES || delayMs <= 0 || delayMs > MAX_DELAY_MS)
            return null;
        byte[] data = new byte[2 + cast.length];
        data[0] = (byte)(delayMs >>> 8);
        data[1] = (byte)delayMs;
        System.arraycopy(cast, 0, data, 2, cast.length);
        return data;
    }

    public static int delay(NodeLink.Frame frame, int peer, int frontend, int game) {
        if (frame.proxyId != RELEASE || peer != frontend || frame.payload == null || frame.payload.length <= 2
                || frame.payload.length > MAX_RELEASE_BYTES + 2
                || !RayViewTiming.belongsTo(frame.src, frame.dst, Guid.node(frame.src), Guid.os(frame.src), game)) return 0;
        int ms = (frame.payload[0] & 255) << 8 | (frame.payload[1] & 255);
        return ms <= MAX_DELAY_MS ? ms : 0;
    }

    public static NodeLink.Frame cast(NodeLink.Frame frame) {
        return new NodeLink.Frame(RayViewTiming.SKILL_STATE, frame.flags, frame.src, frame.dst,
                Arrays.copyOfRange(frame.payload, 2, frame.payload.length));
    }
}
