package dfhost.proxy;


public final class Roa64Party {
    private Roa64Party() { }

    private static void copy(ProxyCodec.Source in, ProxyCodec.Sink out, int size) throws ProxyCodecException {
        in.need(size); out.bytes(in.buf, in.pos, size); in.pos += size;
    }
    private static void guid(ProxyCodec codec, ProxyCodec.Source in, ProxyCodec.Sink out) throws ProxyCodecException {
        int start = in.pos;
        int type = in.u16();
        if (type != 0xffff) {
            if (type != codec.classOf(codec.table().newGuid(0)).id) throw new ProxyCodecException("Expected party GUID");
            in.need(8); in.pos += 8;
        }
        out.bytes(in.buf, start, in.pos - start);
    }
    private static void string(ProxyCodec.Source in, ProxyCodec.Sink out) throws ProxyCodecException {
        int start = in.pos; ProxyCodec.readString(in); out.bytes(in.buf, start, in.pos - start);
    }
    private static void classic(ProxyCodec.Source in) throws ProxyCodecException {
        if (in.u8() != 0) throw new ProxyCodecException("Extended RoA party mode is not supported");
    }
    public static boolean requestType(int id) { return id == 727 || id == 732 || id == 742; }

    public static byte[] request(ProxyCodec codec, int id, byte[] payload, long src, long dst) throws ProxyCodecException {
        ProxyCodec.Source in = new ProxyCodec.Source(payload, 0, payload.length);
        ProxyCodec.Sink out = new ProxyCodec.Sink(payload.length);
        if (id == 727) {
            copy(in, out, 4); guid(codec, in, out);
            copy(in, out, 1); guid(codec, in, out);
            classic(in);
            copy(in, out, 4); string(in, out); string(in, out);
            copy(in, out, 8); string(in, out);
            in.i32();
        } else if (id == 732) {
            copy(in, out, 1); classic(in); copy(in, out, 4);
            guid(codec, in, out); guid(codec, in, out);
        } else if (id == 742) {
            copy(in, out, 5); string(in, out); classic(in); string(in, out);
        } else throw new ProxyCodecException("Not a translated party request");
        if (in.remaining() != 0) throw new ProxyCodecException("Trailing RoA party request bytes");
        byte[] result = out.toByteArray();
        Object decoded = codec.decode(id, result, new long[]{src, dst});
        if (id == 727) try {
            for (String field : new String[]{"gQ", "dCC"}) {
                Object value = decoded.getClass().getField(field).get(decoded);
                if (value == null || codec.table().guidValue(value) != dst)
                    throw new ProxyCodecException("Party creator must be the requesting character");
            }
        } catch (ReflectiveOperationException error) { throw new ProxyCodecException("Party creator schema mismatch", error); }
        return result;
    }

    public static byte[] response(ProxyCodec codec, int id, byte[] payload, long src, long dst) throws ProxyCodecException {
        if (id == 738) {
            Object message = codec.decode(id, payload, new long[]{src, dst});
            try {
                Object invitation = message.getClass().getField("hpu").get(message);
                if (invitation == null || (codec.classOf(invitation).id != 702 && codec.classOf(invitation).id != 745))
                    throw new ProxyCodecException("Unsupported party invitation schema");
                if (codec.classOf(invitation).id == 745) {

                    ProxyCodec.Sink output = new ProxyCodec.Sink(payload.length + 16);
                    output.bytes(payload, 0, payload.length); output.i32(0);
                    ProxyCodec.writeString(output, null);
                    return output.toByteArray();
                }
            } catch (ReflectiveOperationException error) { throw new ProxyCodecException("Party invitation schema mismatch", error); }

            byte[] result = new byte[payload.length + 4];
            System.arraycopy(payload, 0, result, 0, payload.length);
            return result;
        }
        if (id != 729 && id != 731 && id != 742) return payload;
        codec.decode(id, payload, new long[]{src, dst});
        ProxyCodec.Source in = new ProxyCodec.Source(payload, 0, payload.length);
        ProxyCodec.Sink out = new ProxyCodec.Sink(payload.length + 12);
        copy(in, out, 1);
        if (id == 731) {
            out.u8(0); copy(in, out, 8); copy(in, out, 4); guid(codec, in, out); out.i32(0);
        } else if (id == 729) {
            out.u8(0); out.u8(0); copy(in, out, 4); guid(codec, in, out); out.i32(0);
            string(in, out); string(in, out); out.i32(0); guid(codec, in, out);
        } else {
            copy(in, out, 4); string(in, out); out.u8(0); string(in, out);
        }
        if (in.remaining() != 0) throw new ProxyCodecException("Trailing baseline party response bytes");
        return out.toByteArray();
    }


    public static byte[] confirmationReply(ProxyCodec codec, byte[] payload, long src, long dst) throws ProxyCodecException {
        ProxyCodec.Source in = new ProxyCodec.Source(payload, 0, payload.length);
        ProxyCodec.Sink out = new ProxyCodec.Sink(payload.length);
        int reliable = in.u8();
        if (reliable > 1) throw new ProxyCodecException("Invalid confirmation header");
        out.u8(reliable);
        int type = in.u16(); out.u16(type);
        if (type == 747) out.i32(in.i32());
        else if (type != 746) throw new ProxyCodecException("Unsupported confirmation reply type");
        guid(codec, in, out);
        if (in.i32() != 0) throw new ProxyCodecException("Extended confirmation modes are not supported");
        out.i32(in.i32());
        if (in.remaining() != 0) throw new ProxyCodecException("Trailing confirmation data");
        byte[] legacy = out.toByteArray();
        codec.decode(749, legacy, new long[] {src, dst});
        return legacy;
    }
}
