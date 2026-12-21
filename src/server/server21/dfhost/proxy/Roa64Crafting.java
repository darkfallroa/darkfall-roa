package dfhost.proxy;


public final class Roa64Crafting {
    private Roa64Crafting() { }
    public static boolean ownedTarget(int client,int character,int server,long src,long dst){
        return character>0&&dfhost.frontend.Guid.node(src)==client&&dfhost.frontend.Guid.os(dst)==character
            &&dfhost.frontend.Guid.obj(dst)>0&&dfhost.frontend.Guid.node(dst)==server;
    }

    public static byte[] response(ProxyCodec codec, byte[] payload, long src, long dst)
            throws ProxyCodecException {
        codec.decode(649, payload, new long[]{src, dst});
        ProxyCodec.Source input = new ProxyCodec.Source(payload, 0, payload.length);
        input.u8();
        int count = input.u16();
        if (count != 0xffff) {
            input.need(count * 4);
            input.pos += count * 4;
        }
        input.u8();
        int beforeTags = input.pos;
        input.i32(); input.i32();
        int afterTags = input.pos;
        ProxyCodec.Sink out = new ProxyCodec.Sink(payload.length + 12);
        out.bytes(payload, 0, beforeTags);

        byte[] container=codec.encodeNested(codec.table().newGuid(src));
        out.bytes(container,0,container.length);
        out.bytes(payload, beforeTags, afterTags - beforeTags);
        out.u16(0);
        out.bytes(payload, afterTags, payload.length - afterTags);
        return out.toByteArray();
    }

    public static byte[] request(ProxyCodec codec,byte[] payload,long src,long dst)throws ProxyCodecException {
        ProxyCodec.Source in=new ProxyCodec.Source(payload,0,payload.length);
        in.u8();int count=in.u16();
        if(count!=0xffff&&count>256)throw new ProxyCodecException("Invalid crafting skill list");

        if(count!=0xffff){in.need(count*4);in.pos+=count*4;}
        if(in.u8()!=0)throw new ProxyCodecException("A remote client cannot declare a static workstation session");
        int beforeContainer=in.pos;
        int type=in.u16();
        if(type==240)in.i64();else if(type!=0xffff)throw new ProxyCodecException("Invalid dynamic container identifier");
        int afterContainer=in.pos;
        in.i32();in.i32();int beforeUnlocks=in.pos;
        int unlocks=in.u16();
        if(unlocks!=0 && unlocks!=0xffff)throw new ProxyCodecException("Client cannot supply recipe unlocks");
        ProxyCodec.Sink out=new ProxyCodec.Sink(payload.length);
        out.bytes(payload,0,beforeContainer);
        out.bytes(payload,afterContainer,beforeUnlocks-afterContainer);
        out.bytes(payload,in.pos,payload.length-in.pos);
        byte[] result=out.toByteArray();
        Object request=codec.decode(649,result,new long[]{src,dst});
        try {
            int station=request.getClass().getField("akl").getInt(request);
            if(station!=200101&&station!=990471)
                throw new ProxyCodecException("Crafting must use a personal tool or a server-validated portable bench");
        }catch(ReflectiveOperationException error){throw new ProxyCodecException("Unexpected crafting request schema",error);}
        return result;
    }
}
