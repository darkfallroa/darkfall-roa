package dfhost.proxy;


public final class Roa64Commands {
    private Roa64Commands() { }

    private static int bool(ProxyCodec.Source in) throws ProxyCodecException {
        int value = in.u8();
        if (value > 1) throw new ProxyCodecException("Invalid command boolean");
        return value;
    }

    public static byte[] request(ProxyCodec codec, int id, byte[] bytes, long src, long dst, int access) throws Exception {
        if (bytes.length > 131072) throw new ProxyCodecException("Command too large");
        ProxyCodec.Source in = new ProxyCodec.Source(bytes, 0, bytes.length);
        ProxyCodec.Sink out = new ProxyCodec.Sink(bytes.length);
        if (id == 577) {

            out.i32(in.i32()); out.u8(bool(in)); bool(in);
        } else if (id == 929) {

            if (access < 2 || access > 16) throw new ProxyCodecException("Equipment commands require GM access");
            out.u8(bool(in)); out.u8(bool(in)); out.i32(in.i32()); out.u8(bool(in));
            int count = in.u16();
            if (count == 0xffff || count > 256) throw new ProxyCodecException("Invalid equipment count");
            out.u16(count);
            for (int i = 0; i < count; i++) item(codec, in, out);
        } else if (id == 1486) {

            if (access < 2 || access > 16) throw new ProxyCodecException("Player summon requires GM access");
            int character = in.i32();
            int reliable = bool(in);
            int operation = in.i32();
            Object target = codec.decodeNestedFrom(in);
            String name = ProxyCodec.readString(in);
            if (operation != 1 || character != 0 || target != null)
                throw new ProxyCodecException("Only legacy name-based SUMMON_PLAYER is implemented");
            if (name == null || name.trim().length() == 0 || name.length() > 128)
                throw new ProxyCodecException("Invalid summon player name");
            for (int i = 0; i < name.length(); i++)
                if (Character.isISOControl(name.charAt(i))) throw new ProxyCodecException("Control character in player name");
            out.u8(reliable); out.i32(operation); ProxyCodec.writeString(out,name);
        } else throw new ProxyCodecException("Not a translated native command");
        if (in.remaining() != 0) throw new ProxyCodecException("Trailing native command bytes");
        byte[] result = out.toByteArray();
        codec.decode(id, result, new long[]{src, dst});
        return result;
    }

    private static void item(ProxyCodec codec, ProxyCodec.Source in, ProxyCodec.Sink out) throws Exception {
        if (in.u16() != 557) throw new ProxyCodecException("Expected equipment item 557");
        out.u16(557); out.u8(bool(in));
        int attributes = in.u16(); out.u16(attributes);
        if (attributes != 0xffff) {
            if (attributes > 256) throw new ProxyCodecException("Too many item attributes");
            Class<?> type = codec.table().byId(557).javaClass().getField("jZ").getType().getComponentType();
            for (int j = 0; j < attributes; j++) {
                Object value = codec.decodeNestedFrom(in);
                if (value == null || !type.isInstance(value)) throw new ProxyCodecException("Invalid item attribute");
                byte[] attribute = codec.encodeNested(value);
                out.bytes(attribute, 0, attribute.length);
            }
        }

        String skin = ProxyCodec.readString(in);
        if (skin != null && skin.length() != 0) throw new ProxyCodecException("Skinned admin items are not implemented");
        out.i32(in.i32());
        if (in.i32() != 0) throw new ProxyCodecException("Special admin item discriminator is not implemented");
        out.i32(in.i32()); out.i32(in.i32());
        int children = in.u16();
        if (children != 0 && children != 0xffff) throw new ProxyCodecException("Nested admin item containers are not implemented");
    }
}
