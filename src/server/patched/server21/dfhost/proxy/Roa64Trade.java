package dfhost.proxy;


public final class Roa64Trade {
    private Roa64Trade() { }
    public static byte[] accept(ProxyCodec codec, byte[] payload, long src, long dst) throws ProxyCodecException {
        ProxyCodec.Source in=new ProxyCodec.Source(payload,0,payload.length);
        ProxyCodec.Sink out=new ProxyCodec.Sink(payload.length);
        int accepted=in.u8(),reliable=in.u8();
        if(accepted>1 || reliable>1)throw new ProxyCodecException("Invalid trade flags");
        out.u8(accepted);out.u8(reliable);
        if(accepted==1){items(in,out);items(in,out);}
        if(in.remaining()!=0)throw new ProxyCodecException("Trailing native trade data");
        byte[] legacy=out.toByteArray();

        codec.decode(802,legacy,new long[]{src,dst});
        return legacy;
    }
    private static void items(ProxyCodec.Source in,ProxyCodec.Sink out)throws ProxyCodecException {
        int count=in.u16();
        if(count>256)throw new ProxyCodecException("Too many trade item entries");
        out.u16(count);
        for(int i=0;i<count;i++){
            if(in.u16()!=684)throw new ProxyCodecException("Expected native trade item info");
            out.u16(684);
            if(in.u16()!=240)throw new ProxyCodecException("Expected trade item GUID");
            out.u16(240);out.u64(in.i64());
            in.i32();
            String label=ProxyCodec.readString(in);
            if(label!=null && label.length()>256)throw new ProxyCodecException("Trade item label too long");
            int quantity=in.i32(),type=in.i32();
            if(quantity<=0 || type<=0)throw new ProxyCodecException("Invalid trade item quantity/type");
            out.i32(quantity);out.i32(type);
        }
    }
}
