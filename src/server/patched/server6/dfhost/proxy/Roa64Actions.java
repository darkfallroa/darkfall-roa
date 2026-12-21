package dfhost.proxy;

import java.lang.reflect.Field;


public final class Roa64Actions {
    private static final int[] TO_ROA = {0, 5, 6, 8, 9, 11, 12, 13, 14, 16, 17, 18, 19};
    private Roa64Actions() { }

    public static int toClient(int legacy) throws ProxyCodecException {
        if (legacy < 0 || legacy >= TO_ROA.length) throw new ProxyCodecException("Unknown context action " + legacy);
        return TO_ROA[legacy];
    }

    public static int toServer(int nativeAction) throws ProxyCodecException {
        for (int i = 0; i < TO_ROA.length; i++) if (TO_ROA[i] == nativeAction) return i;
        throw new ProxyCodecException("RoA context action " + nativeAction + " has no Infinite implementation");
    }

    public static byte[] request(ProxyCodec codec, byte[] bytes, long src, long dst) throws Exception {
        Object message = codec.decode(669, bytes, new long[]{src, dst});
        Field action = message.getClass().getField("hXS");
        action.setInt(message, toServer(action.getInt(message)));
        return codec.encode(message).payload;
    }

    public static byte[] menu(ProxyCodec codec, byte[] bytes, long src, long dst) throws Exception {
        Object message = codec.decode(704, bytes, new long[]{src, dst});
        Field field = message.getClass().getField("jTQ");
        int[] actions = (int[]) field.get(message);
        if (actions != null) {
            if (actions.length > TO_ROA.length) throw new ProxyCodecException("Context menu too large");
            int[] mapped = new int[actions.length];
            for (int i = 0; i < actions.length; i++) mapped[i] = toClient(actions[i]);
            field.set(message, mapped);
        }
        return codec.encode(message).payload;
    }
}
