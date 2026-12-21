package dfhost.proxy;


public final class Roa64Skills {
    private Roa64Skills() { }


    public static byte[] result(ProxyCodec codec, byte[] payload, long src, long dst)
            throws ProxyCodecException {
        codec.decode(1481, payload, new long[]{src, dst});
        byte[] result = new byte[payload.length + 2];
        result[0] = payload[0];
        System.arraycopy(payload, 1, result, 3, payload.length - 1);
        return result;
    }

    public static byte[] request(ProxyCodec codec, byte[] payload, long src, long dst)
            throws ProxyCodecException {
        ProxyCodec.Source input = new ProxyCodec.Source(payload, 0, payload.length);
        int reliable = input.u8();
        int config = input.i32();
        if ((config & ~0x57f) != 0) throw new ProxyCodecException("Extended RoA skill mode is not implemented: 0x" + Integer.toHexString(config));
        input.i32();
        input.u8();
        input.i32();
        input.i32();
        input.i32();
        if ((config & 1) != 0) {
            int count = input.u16();
            if (count != 0xffff) {
                if (count > 0xf000) throw new ProxyCodecException("Invalid direction count");
                input.need(count);
                input.pos += count;
            }
        }
        int extra = input.pos;
        if ((config & 0x100) != 0 && input.u8() != 0)
            throw new ProxyCodecException("Alternate RoA interaction is not implemented");
        int afterInteraction = input.pos;
        if ((config & 2) != 0) input.u8();
        int beforeVariants = input.pos;
        if ((config & 0x400) != 0) {
            int count=input.u16();
            if(count!=0xffff) {
                if(count>64)throw new ProxyCodecException("Invalid ingredient variant count");
                for(int i=0;i<count;i++)if(input.i32()!=0)
                    throw new ProxyCodecException("Alternate recipe ingredients need a backend recipe definition");
            }
        }
        int afterVariants=input.pos;
        ProxyCodec.Sink output = new ProxyCodec.Sink(payload.length);
        output.u8(reliable);
        output.i32(config & 0x7f);
        output.bytes(payload, 14, extra - 14);
        output.bytes(payload, afterInteraction, beforeVariants-afterInteraction);
        output.bytes(payload, afterVariants, payload.length-afterVariants);
        byte[] legacy = output.toByteArray();
        codec.decode(471, legacy, new long[]{src, dst});
        return legacy;
    }
}
