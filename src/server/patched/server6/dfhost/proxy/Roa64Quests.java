package dfhost.proxy;

import java.lang.reflect.Array;


public final class Roa64Quests {
    private Roa64Quests() { }

    private static Object value(ProxyCodec codec, Object object, String field) throws Exception {
        for (ProxyTable.WireField f : codec.classOf(object).payload())
            if (field.equals(f.name)) return f.field().get(object);
        throw new ProxyCodecException("Missing baseline quest field " + field);
    }

    private static void nested(ProxyCodec codec, ProxyCodec.Sink out, Object object) throws Exception {
        byte[] bytes = codec.encodeNested(object);
        out.bytes(bytes, 0, bytes.length);
    }

    private static void ints(ProxyCodec.Sink out, Object array) throws ProxyCodecException {
        if (array == null) { out.u16(0xffff); return; }
        int length = Array.getLength(array);
        if (length > ProxyCodec.MAX_ARRAY) throw new ProxyCodecException("Quest array too large");
        out.u16(length);
        for (int i = 0; i < length; i++) out.i32(Array.getInt(array, i));
    }


    private static void localized(ProxyCodec codec, ProxyCodec.Sink out, Object text) throws Exception {
        out.u16(2154);
        if (text == null) {
            out.u16(303);
            ProxyCodec.writeString(out, "");
        } else {
            int id = codec.classOf(text).id;
            if (id < 303 || id > 306) throw new ProxyCodecException("Unsupported legacy quest text proxy " + id);
            nested(codec, out, text);
        }
        out.u16(0);
        out.u16(0);
    }

    public static byte[] reply(ProxyCodec codec, byte[] payload, long src, long dst) throws Exception {
        Object message = codec.decode(480, payload, new long[]{src, dst});
        ProxyCodec.Sink out = new ProxyCodec.Sink(payload.length + 128);
        nested(codec, out, value(codec, message, "mu"));
        out.u8(((Boolean) value(codec, message, "jse")).booleanValue() ? 1 : 0);
        out.i32(((Number) value(codec, message, "bu")).intValue());
        ints(out, value(codec, message, "ctT"));
        Object quests = value(codec, message, "ctV");
        if (quests == null) out.u16(0xffff);
        else {
            int length = Array.getLength(quests);
            if (length > ProxyCodec.MAX_ARRAY) throw new ProxyCodecException("Too many quests");
            out.u16(length);
            for (int i = 0; i < length; i++) {
                Object quest = Array.get(quests, i);
                if (quest == null || codec.classOf(quest).id != 481) throw new ProxyCodecException("Unexpected quest entry");
                out.u16(481);
                out.i32(((Number) value(codec, quest, "gbt")).intValue());
                nested(codec, out, value(codec, quest, "GUID"));
                localized(codec, out, value(codec, quest, "gbs"));
                out.i32(0);
                localized(codec, out, value(codec, quest, "gbq"));
                ProxyCodec.writeString(out, (String) value(codec, quest, "gbp"));
                Object rewards = value(codec, quest, "gbv");
                Object quantities = value(codec, quest, "gbu");
                ints(out, rewards == null ? new int[0] : rewards);
                ints(out, quantities == null ? new int[0] : quantities);
                localized(codec, out, value(codec, quest, "gbr"));
                out.i32(((Number) value(codec, quest, "gbo")).intValue());
                out.i32(((Number) value(codec, quest, "Type")).intValue());
            }
        }
        ints(out, value(codec, message, "ctU"));
        nested(codec, out, value(codec, message, "mv"));
        return out.toByteArray();
    }
}
