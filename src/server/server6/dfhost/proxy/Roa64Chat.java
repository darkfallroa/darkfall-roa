package dfhost.proxy;


public final class Roa64Chat {
    private static final int[] TO_ROA = {0, 1, 2, 4, 6, 8, 10, 12, 13, 14, 15, 16, 17, 18, 20, 22, 23, 24, 26, 27, 28};
    private Roa64Chat() { }

    public static int toClient(int legacy) throws ProxyCodecException {
        if (legacy < 0 || legacy >= TO_ROA.length) throw new ProxyCodecException("Unknown chat audience " + legacy);
        return TO_ROA[legacy];
    }

    public static int toServer(int nativeChannel) throws ProxyCodecException {

        switch (nativeChannel) {
            case 3: nativeChannel = 2; break;
            case 5: nativeChannel = 4; break;
            case 7: nativeChannel = 6; break;
            case 9: nativeChannel = 8; break;
            case 11: nativeChannel = 10; break;
            case 19: nativeChannel = 18; break;
            case 21: nativeChannel = 20; break;
            case 25: nativeChannel = 24; break;
        }
        for (int i = 0; i < TO_ROA.length; i++) if (TO_ROA[i] == nativeChannel) return i;
        throw new ProxyCodecException("RoA chat audience " + nativeChannel + " is not supported");
    }

    public static boolean requestType(int id) { return id == 230 || id == 849; }
    public static boolean responseType(int id) { return id == 4 || id == 849; }

    public static byte[] request(ProxyCodec codec, int id, byte[] bytes, long src, long dst) throws Exception {
        if (!requestType(id)) throw new ProxyCodecException("Not a client chat request");
        return map(codec, id, bytes, src, dst, false);
    }

    public static byte[] response(ProxyCodec codec, int id, byte[] bytes, long src, long dst) throws Exception {
        if (!responseType(id)) return bytes;
        byte[] mapped = map(codec, id, bytes, src, dst, true);
        if (id != 4) return mapped;

        byte[] extended = new byte[mapped.length + 2];
        System.arraycopy(mapped, 0, extended, 0, mapped.length);
        extended[mapped.length] = (byte) 0xff;
        extended[mapped.length + 1] = (byte) 0xff;
        return extended;
    }

    private static byte[] map(ProxyCodec codec, int id, byte[] bytes, long src, long dst, boolean outgoing) throws Exception {
        if (bytes.length > 65536) throw new ProxyCodecException("Chat record too large");
        Object message = codec.decode(id, bytes, new long[]{src, dst});
        java.lang.reflect.Field channel = message.getClass().getField("dNi");
        channel.setInt(message, outgoing ? toClient(channel.getInt(message)) : toServer(channel.getInt(message)));
        return codec.encode(message).payload;
    }
}
