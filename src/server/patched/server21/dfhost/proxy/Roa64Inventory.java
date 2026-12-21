package dfhost.proxy;


public final class Roa64Inventory {
    private static final int DROP_SLOT=-2147483548;
    public static final int SPLIT_GROUND_DROP=4;
    private Roa64Inventory() { }

    private static byte[] guid(ProxyCodec.Source input,boolean required) throws ProxyCodecException {
        int start=input.pos,type=input.u16();
        if(type==240)input.i64();
        else if(type!=0xffff || required)throw new ProxyCodecException("Expected inventory GUID");
        byte[] bytes=new byte[input.pos-start];System.arraycopy(input.buf,start,bytes,0,bytes.length);return bytes;
    }
    private static void append(ProxyCodec.Sink output,byte[] bytes){output.bytes(bytes,0,bytes.length);}


    public static byte[] split(ProxyCodec codec,byte[] payload,long src,long dst)throws Exception {
        ProxyCodec.Source in=new ProxyCodec.Source(payload,0,payload.length);
        int reliable=in.u8(),correlation=in.i32(),operation=in.i32();
        if(reliable>1)throw new ProxyCodecException("Invalid inventory operation header");
        if(operation==1) {
            Object merge=codec.decode(561,payload,new long[]{src,dst});
            for(String name:new String[]{"dZf","dZg","dZi","dZh","jjm"})
                if(merge.getClass().getField(name).get(merge)==null)throw new ProxyCodecException("Merge requires existing source and target items");
            return payload;
        }
        if(operation==SPLIT_GROUND_DROP) {
            guid(in,true);
            guid(in,true);
            int keep=in.i32(), count=in.i32();
            if(in.remaining()!=0 || keep<=0 || count<=0 || (long)keep+count>Integer.MAX_VALUE)
                throw new ProxyCodecException("Invalid ground drop quantities or unexpected target");
            codec.decode(561,payload,new long[]{src,dst});
            return payload;
        }
        if(operation!=2)throw new ProxyCodecException("Unsupported inventory split operation");
        byte[] container=guid(in,true);int slot=in.i32();byte[] item=guid(in,true);
        int count=in.i32(),rotation=in.i32();byte[] targetReference=guid(in,false);
        byte[] targetContainer=guid(in,true),targetInventory=guid(in,true);
        if(in.remaining()!=0 || count<=0 || slot< -1)throw new ProxyCodecException("Invalid split quantity/slot or trailing data");
        ProxyCodec.Sink out=new ProxyCodec.Sink(payload.length);
        out.u8(reliable);out.i32(correlation);out.i32(operation);append(out,container);append(out,item);
        out.i32(slot);out.i32(count);out.i32(rotation);append(out,targetReference);
        append(out,targetContainer);append(out,targetInventory);
        byte[] legacy=out.toByteArray();codec.decode(561,legacy,new long[]{src,dst});return legacy;
    }


    public static byte[] splitReply(ProxyCodec codec,byte[] payload,long src,long dst)throws Exception {
        Object reply=codec.decode(562,payload,new long[]{src,dst});
        Class<?> type=reply.getClass();int operation=type.getField("FO").getInt(reply);
        if(operation!=1 && operation!=2 && operation!=SPLIT_GROUND_DROP)
            throw new ProxyCodecException("Unsupported split/merge reply operation");
        boolean success=type.getField("eAN").getBoolean(reply);
        ProxyCodec.Sink out=new ProxyCodec.Sink(payload.length);
        out.u8(type.getField("jse").getBoolean(reply)?1:0);out.i32(type.getField("bu").getInt(reply));
        out.u8(success?1:0);out.i32(operation);append(out,codec.encodeNested(type.getField("dZf").get(reply)));
        if(!success) {
            java.lang.reflect.Field reason=type.getDeclaredField("aXI");reason.setAccessible(true);
            out.i32(reason.getInt(reply));
        }
        if(operation!=SPLIT_GROUND_DROP) {
            append(out,codec.encodeNested(type.getField("dZi").get(reply)));
            append(out,codec.encodeNested(type.getField("jjm").get(reply)));
        }
        return out.toByteArray();
    }

    public static byte[] move(ProxyCodec codec, byte[] payload, long src, long dst)
            throws ProxyCodecException {
        return move(codec,payload,src,dst,false);
    }
    public static byte[] move(ProxyCodec codec,byte[] payload,long src,long dst,int client,int character,int server)
            throws ProxyCodecException {
        boolean own=character>0&&dfhost.frontend.Guid.node(src)==client
                &&dfhost.frontend.Guid.node(dst)==server&&dfhost.frontend.Guid.os(dst)==character;
        return move(codec,payload,src,dst,own);
    }
    private static byte[] move(ProxyCodec codec,byte[] payload,long src,long dst,boolean ownDeletion)
            throws ProxyCodecException {
        ProxyCodec.Source input = new ProxyCodec.Source(payload, 0, payload.length);
        int special = input.u8();
        int reliable = input.u8();
        int drop = input.u8();
        if (special != 0 || drop > 1)
            throw new ProxyCodecException("RoA special-token operation or invalid drop flag");
        int guidStart = input.pos;
        int type = input.u16();
        if (type == 240) input.i64();
        else if (type != 0xffff) throw new ProxyCodecException("Invalid move correlation GUID type");
        int guidEnd = input.pos;
        if (input.u8() != 1) throw new ProxyCodecException("Inventory operation must retain normal operation gates");
        ProxyCodec.Sink output = new ProxyCodec.Sink(payload.length);
        output.u8(reliable);
        output.bytes(payload, guidStart, guidEnd - guidStart);
        output.bytes(payload, input.pos, payload.length - input.pos);
        byte[] legacy = output.toByteArray();
        Object decoded = codec.decode(389, legacy, new long[]{src, dst});
        try {
            java.lang.reflect.Field slot=decoded.getClass().getField("GU");
            Object target=decoded.getClass().getField("dZh").get(decoded);
            if(slot.getInt(decoded)==DROP_SLOT)throw new ProxyCodecException("Reserved server drop slot");
            if(drop==1) {
                if(target!=null)throw new ProxyCodecException("A ground drop cannot specify another inventory");
                slot.setInt(decoded,DROP_SLOT);
                return codec.encode(decoded).payload;
            }
            if (target == null) {
                if(!ownDeletion||slot.getInt(decoded)!=-1
                        ||!existingGuid(codec,decoded.getClass().getField("dZf").get(decoded))
                        ||!existingGuid(codec,decoded.getClass().getField("dZg").get(decoded))
                        ||decoded.getClass().getField("dZi").get(decoded)!=null)
                    throw new ProxyCodecException("Deletion must target the authenticated character inventory and an existing source item");


            }
        } catch (ReflectiveOperationException e) {
            throw new ProxyCodecException("Unexpected baseline item-move schema", e);
        }
        return legacy;
    }
    private static boolean existingGuid(ProxyCodec codec,Object value)throws ProxyCodecException {
        return value!=null&&codec.table().guidValue(value)!=0;
    }
}
