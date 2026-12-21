package dfhost.proxy;


public final class Roa64Controllers {
    private Roa64Controllers() { }

    public static byte[] response(ProxyCodec codec, byte[] payload, long src, long dst)
            throws ProxyCodecException {
        codec.decode(489, payload, new long[]{src, dst});
        byte[] result = new byte[payload.length + 2];
        System.arraycopy(payload, 0, result, 0, 5);


        result[5] = (byte)255;
        result[6] = (byte)255;
        System.arraycopy(payload, 5, result, 7, payload.length - 5);
        return result;
    }
}
