package dfhost.proxy;


public final class Roa64HarvestNodes {
    public static final int WATCH=1959,UNWATCH=1960,REPLY=1926,INTERNAL=0x7f21;
    public static byte[] envelope(int kind,byte[] bytes)throws ProxyCodecException{
        if(kind!=WATCH&&kind!=UNWATCH)throw new ProxyCodecException("Not a node subscription");
        ProxyCodec.Source in=new ProxyCodec.Source(bytes,0,bytes.length);
        if(in.u8()>1||in.u16()!=240)throw new ProxyCodecException("Invalid resource subscription");
        long mesh=in.i64();int resource=kind==WATCH?in.i32():0;
        if(in.pos!=bytes.length||mesh==0||kind==WATCH&&resource<=0)throw new ProxyCodecException("Invalid node identity");
        ProxyCodec.Sink out=new ProxyCodec.Sink(16);out.i32(kind);out.u64(mesh);out.i32(resource);return out.toByteArray();
    }
    public static byte[] counts(int current,int maximum){
        if(maximum<1||current<0||current>maximum)throw new IllegalArgumentException("Invalid node capacity");

        ProxyCodec.Sink out=new ProxyCodec.Sink(13);out.i32(current);out.u8(1);out.i32(maximum);out.i32(0);return out.toByteArray();
    }
    private Roa64HarvestNodes(){}
}
