package dfhost.proxy;


public final class Roa64Effects {
    private Roa64Effects() { }

    private static Object field(ProxyCodec codec,Object object,String name)throws Exception {
        for(ProxyTable.WireField f:codec.classOf(object).payload())if(f.name.equals(name))return f.field().get(object);
        throw new ProxyCodecException("Missing effect field "+name);
    }

    public static byte[] config(ProxyCodec codec,Object config)throws Exception {
        if(config==null)return codec.encodeNested(null);
        if(codec.classOf(config).id!=308)throw new ProxyCodecException("Expected special-effect config");
        byte[] old=codec.encodeNested(config);
        ProxyCodec.Source input=new ProxyCodec.Source(old,0,old.length);
        if(input.u16()!=308)throw new ProxyCodecException("Wrong effect config type");
        int flags=input.i32(),effect=input.i32();long start=input.i64();
        int targetStart=input.pos;codec.decodeNestedFrom(input);codec.decodeNestedFrom(input);
        int tail=input.pos;
        ProxyCodec.Sink out=new ProxyCodec.Sink(old.length+24);
        out.u16(308);

        out.u8(0);out.u16(0xffff);out.u8(0);out.i32(0);
        int instrument=0,note=0;
        if(effect==Math.abs("se_instrument_note".hashCode())) {
            Object carrier=field(codec,config,"SourcePosition");
            if(carrier==null)throw new ProxyCodecException("Instrument note has no metadata");
            float x=carrier.getClass().getField("x").getFloat(carrier),y=carrier.getClass().getField("y").getFloat(carrier);
            instrument=(int)x;note=(int)y;
            if(x!=instrument||y!=note||instrument<1||instrument>4||note<0||note>127)
                throw new ProxyCodecException("Invalid instrument metadata");
        }
        out.i32(flags);out.i32(instrument);out.i32(note);out.i32(effect);out.u64(start);
        out.bytes(old,targetStart,tail-targetStart);out.i32(0);
        out.bytes(old,tail,old.length-tail);
        return out.toByteArray();
    }

    public static byte[] record(ProxyCodec codec,int id,byte[] payload,long src,long dst)throws Exception {
        if(id<821||id>824)throw new ProxyCodecException("Not an effect config record");
        Object message=codec.decode(id,payload,new long[]{src,dst});
        Object value=field(codec,message,"dxf");
        byte[] old=codec.encodeNested(value),replacement=config(codec,value);
        byte[] result=new byte[payload.length-old.length+replacement.length];
        result[0]=payload[0];
        System.arraycopy(replacement,0,result,1,replacement.length);
        System.arraycopy(payload,1+old.length,result,1+replacement.length,payload.length-1-old.length);
        return result;
    }

    public static byte[] property(ProxyCodec codec,Object value)throws Exception {
        byte[] old=codec.encodeNested(value);
        Object config=field(codec,value,"jqx");
        byte[] previous=codec.encodeNested(config),replacement=config(codec,config);
        byte[] result=new byte[old.length-previous.length+replacement.length];
        int offset=old.length-previous.length;
        System.arraycopy(old,0,result,0,offset);System.arraycopy(replacement,0,result,offset,replacement.length);
        return result;
    }

    private static void nested(ProxyCodec codec,ProxyCodec.Sink out,Object message,String name)throws Exception {
        byte[] bytes=codec.encodeNested(field(codec,message,name));out.bytes(bytes,0,bytes.length);
    }


    public static byte[] direct(ProxyCodec codec,byte[] payload,long src,long dst)throws Exception {
        Object message=codec.decode(1716,payload,new long[]{src,dst});
        ProxyCodec.Sink out=new ProxyCodec.Sink(payload.length+32);
        out.u8(((Boolean)field(codec,message,"hsU")).booleanValue()?1:0);
        out.u8(0);out.u16(0xffff);out.u8(0);out.i32(0);
        out.u8(((Boolean)field(codec,message,"jse")).booleanValue()?1:0);
        out.u64(Double.doubleToRawLongBits(((Number)field(codec,message,"Duration")).doubleValue()));
        nested(codec,out,message,"IgnoreSubscriberGUID");
        out.i32(0);out.i32(((Number)field(codec,message,"bu")).intValue());out.i32(0);
        out.i32(((Number)field(codec,message,"hsW")).intValue());
        out.i32(Float.floatToRawIntBits(((Number)field(codec,message,"Power")).floatValue()));
        out.i32(Float.floatToRawIntBits(((Number)field(codec,message,"PowerRadius")).floatValue()));
        out.u8(((Boolean)field(codec,message,"hsV")).booleanValue()?1:0);
        nested(codec,out,message,"SourceObjectGUID");nested(codec,out,message,"SourcePosition");
        nested(codec,out,message,"SourceRotation");nested(codec,out,message,"kl");
        out.i32(((Number)field(codec,message,"SpecialEffectType")).intValue());
        out.u64(Double.doubleToRawLongBits(((Number)field(codec,message,"StartTime")).doubleValue()));
        nested(codec,out,message,"TargetObjectGUID");nested(codec,out,message,"TargetPosition");
        out.i32(-1);out.i32(0);
        return out.toByteArray();
    }
}
