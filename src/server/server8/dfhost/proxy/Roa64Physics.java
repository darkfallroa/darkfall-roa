package dfhost.proxy;

import spenefett.util.SFGUID;


public final class Roa64Physics {
    private Roa64Physics() { }

    public static byte[] outgoing(boolean nativeClient, int type, ProxyCodec codec,
            byte[] payload, long src, long dst) throws ProxyCodecException {
        return nativeClient && type == 466 ? impulse(codec,payload,src,dst) : payload;
    }

    public static byte[] impulse(ProxyCodec codec, byte[] payload, long src, long dst)
            throws ProxyCodecException {
        Object message=codec.decode(466, payload, new long[]{src, dst});
        SFGUID cause=null;
        try {
            SFGUID target=(SFGUID)message.getClass().getField("gQ").get(message);
            SFGUID sender=new SFGUID(src);
            if(src!=0&&target!=null&&sender.equalsObjectSpace(target))cause=sender;
        } catch(ReflectiveOperationException error) { throw new ProxyCodecException("Missing force target",error); }
        ProxyCodec.Sink out = new ProxyCodec.Sink(payload.length + 28);


        out.u8(0); out.u16(0xffff);
        byte[] encodedCause=codec.encodeNested(cause);out.bytes(encodedCause,0,encodedCause.length);
        out.u8(0);
        out.i32(-1); out.i32(0); out.i32(-1);
        out.bytes(payload, 0, payload.length);
        return out.toByteArray();
    }
}
