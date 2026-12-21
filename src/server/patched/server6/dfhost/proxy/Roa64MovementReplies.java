package dfhost.proxy;


public final class Roa64MovementReplies {
    private Roa64MovementReplies() { }

    private static Object field(ProxyCodec codec, Object object, String name) throws Exception {
        for (ProxyTable.WireField f : codec.classOf(object).payload())
            if (f.name.equals(name)) return f.field().get(object);
        throw new ProxyCodecException("Missing movement field " + name);
    }

    public static byte[] response(ProxyCodec codec, int id, byte[] payload, long src, long dst) throws Exception {
        Object message = codec.decode(id, payload, new long[]{src,dst});
        int offset, count;
        if (id == 1087) {
            offset = 9 + codec.encodeNested(field(codec,message,"EndPosition")).length
                    + codec.encodeNested(field(codec,message,"QY")).length;
            count = 2;
        } else if (id == 1836) {
            offset = 5; count = 8;
        } else throw new ProxyCodecException("Not a reviewed movement/status reply");
        byte[] result = new byte[payload.length + count];
        System.arraycopy(payload,0,result,0,offset);
        if (id == 1087) {

            result[offset] = (byte)255; result[offset+1] = (byte)255;
        }

        System.arraycopy(payload,offset,result,offset+count,payload.length-offset);
        return result;
    }
}
