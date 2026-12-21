// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.proxy;

import dfhost.appearance.PremiumSkins;
import dfhost.frontend.Guid;
import dfhost.proxy.ProxyCodec;
import dfhost.proxy.ProxyCodecException;
import dfhost.proxy.ProxyTable;
import dfhost.proxy.Roa64Effects;
import java.lang.reflect.Array;

public final class Roa64State {
    private static final int[] INVENTORY_TYPES = new int[]{0, 1, 2, 4, 9, 10, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 32, 33, 35};

    private Roa64State() {
    }

    public static int inventoryType(int n) throws ProxyCodecException {
        if (n < 0 || n >= INVENTORY_TYPES.length) {
            throw new ProxyCodecException("Unknown legacy inventory category " + n);
        }
        return INVENTORY_TYPES[n];
    }

    private static Object field(ProxyCodec proxyCodec, Object object, String string) throws Exception {
        for (ProxyTable.WireField wireField : proxyCodec.classOf(object).payload()) {
            if (!string.equals(wireField.name)) continue;
            return wireField.field().get(object);
        }
        throw new ProxyCodecException("Missing state field " + string);
    }

    private static byte[] insert(byte[] byArray, int n, int n2) {
        byte[] byArray2 = new byte[byArray.length + n2];
        System.arraycopy(byArray, 0, byArray2, 0, n);
        System.arraycopy(byArray, n, byArray2, n + n2, byArray.length - n);
        return byArray2;
    }

    public static byte[] property(ProxyCodec proxyCodec, Object object) throws Exception {
        return Roa64State.property(proxyCodec, object, 0L);
    }

    public static byte[] property(ProxyCodec proxyCodec, Object object, long l) throws Exception {
        byte[] byArray = proxyCodec.encodeNested(object);
        if (object == null) {
            return byArray;
        }
        int n = proxyCodec.classOf((Object)object).id;
        if (n == 307) {
            return Roa64Effects.property(proxyCodec, object);
        }
        if (n == 326) {
            return Roa64State.insert(byArray, 2, 4);
        }
        if (n == 266 && (((Number)Roa64State.field(proxyCodec, object, "aGI")).intValue() & 1) != 0) {
            return Roa64State.insert(byArray, byArray.length - 4, 2);
        }
        if (n == 790 || n == 792) {
            byte[] byArray2;
            String string = n == 790 ? "exb" : "Ub";
            Object object2 = Roa64State.field(proxyCodec, object, string);
            if (object2 == null) {
                return byArray;
            }
            byte[] byArray3 = proxyCodec.encodeNested(object2);
            String string2 = PremiumSkins.instance().model(Guid.os(l), ((Number)Roa64State.field(proxyCodec, object2, "ResourceType")).intValue());
            ProxyCodec.Sink sink = new ProxyCodec.Sink(128);
            ProxyCodec.writeString(sink, string2);
            byte[] byArray4 = sink.toByteArray();
            if (proxyCodec.classOf((Object)object2).id == 793) {
                byArray2 = Roa64State.splice(byArray3, byArray3.length - 5, byArray4);
            } else if (proxyCodec.classOf((Object)object2).id == 791) {
                byArray2 = Roa64State.splice(byArray3, byArray3.length - 4, byArray4);
                byArray2 = Roa64State.insert(byArray2, byArray2.length, 2);
            } else {
                throw new ProxyCodecException("Unexpected appearance item");
            }
            byte[] byArray5 = new byte[byArray.length - byArray3.length + byArray2.length];
            int n2 = byArray.length - byArray3.length;
            System.arraycopy(byArray, 0, byArray5, 0, n2);
            System.arraycopy(byArray2, 0, byArray5, n2, byArray2.length);
            return byArray5;
        }
        return byArray;
    }

    private static byte[] splice(byte[] byArray, int n, byte[] byArray2) {
        byte[] byArray3 = Roa64State.insert(byArray, n, byArray2.length);
        System.arraycopy(byArray2, 0, byArray3, n, byArray2.length);
        return byArray3;
    }

    public static byte[] snapshot(ProxyCodec proxyCodec, Object object) throws Exception {
        int n = ((Number)Roa64State.field(proxyCodec, object, "aGI")).intValue();
        int n2 = ((Number)Roa64State.field(proxyCodec, object, "ObjectType")).intValue();
        ProxyCodec.Sink sink = new ProxyCodec.Sink(256);
        sink.u8((Boolean)Roa64State.field(proxyCodec, object, "jse") != false ? 1 : 0);
        sink.i32(n);
        Object object2 = Roa64State.field(proxyCodec, object, "bT");
        long l = proxyCodec.table().guidValue(object2);
        byte[] byArray = proxyCodec.encodeNested(object2 == null ? proxyCodec.table().newGuid(0L) : object2);
        sink.bytes(byArray, 0, byArray.length);
        sink.i32(n2);
        if ((n & 3) != 0) {
            sink.i32(((Number)Roa64State.field(proxyCodec, object, "aJE")).intValue());
        }
        if ((n & 5) != 0) {
            Object object3 = Roa64State.field(proxyCodec, object, "Li");
            if (object3 == null) {
                sink.u16(65535);
            } else {
                int n3 = Array.getLength(object3);
                if (n3 > 61440) {
                    throw new ProxyCodecException("Too many state properties");
                }
                sink.u16(n3);
                for (int i = 0; i < n3; ++i) {
                    Object object4 = Array.get(object3, i);
                    byte[] byArray2 = Roa64State.property(proxyCodec, object4, l);
                    if ((n2 == 55 || n2 == 63 || n2 == 95) && object4 != null && proxyCodec.classOf((Object)object4).id == 253 && ((Number)Roa64State.field(proxyCodec, object4, "tj")).intValue() == 1) {
                        int n4 = Roa64State.inventoryType(((Number)Roa64State.field(proxyCodec, object4, "Value")).intValue());
                        int n5 = byArray2.length - 4;
                        for (int j = 0; j < 4; ++j) {
                            byArray2[n5 + j] = (byte)(n4 >>> 8 * j);
                        }
                    }
                    sink.bytes(byArray2, 0, byArray2.length);
                }
            }
        }
        return sink.toByteArray();
    }
}

