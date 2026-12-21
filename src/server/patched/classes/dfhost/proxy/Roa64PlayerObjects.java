// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.proxy;

import dfhost.HostBridge;
import dfhost.frontend.Guid;
import dfhost.proxy.ProxyCodec;
import dfhost.proxy.ProxyCodecException;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Set;

public final class Roa64PlayerObjects {
    private static Method root;
    private static Method snapshot;
    private static final Set<String> notedStates;

    private Roa64PlayerObjects() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static byte[] snapshot(ProxyCodec proxyCodec, byte[] byArray, long l, long l2) throws Exception {
        Object object;
        Object object2 = proxyCodec.decode(368, byArray, new long[]{l, l2});
        if (Guid.os(l) == 8 && (object = object2.getClass().getField("Li").get(object2)) != null) {
            StringBuilder stringBuilder = new StringBuilder();
            for (int i = 0; i < Array.getLength(object); ++i) {
                Object object3 = Array.get(object, i);
                stringBuilder.append(object3 == null ? "null" : proxyCodec.classOf(object3).toString() + ":" + proxyCodec.encodeNested(object3).length).append(';');
            }
            Set<String> set = notedStates;
            synchronized (set) {
                int n = object2.getClass().getField("ObjectType").getInt(object2);
                String string = n + ":" + stringBuilder;
                if (notedStates.size() < 80 && notedStates.add(string)) {
                    File file;
                    HostBridge.hostLog("roa64: state type=" + n + " size=" + byArray.length + " property types " + stringBuilder);
                    String string2 = System.getProperty("dfhost.roa64.samples");
                    if (string2 != null && byArray.length <= 65536 && ((file = new File(string2)).isDirectory() || file.mkdirs())) {
                        try (FileOutputStream fileOutputStream = new FileOutputStream(new File(file, "state-" + notedStates.size() + "-" + byArray.length + ".bin"));){
                            fileOutputStream.write(byArray);
                        }
                    }
                }
            }
        }
        if (snapshot == null) {
            snapshot = Class.forName("DfRoa64BankExtension").getMethod("snapshot", Object.class);
        }
        snapshot.invoke(null, object2);
        return proxyCodec.encode((Object)object2).payload;
    }

    public static byte[] movement(ProxyCodec proxyCodec, byte[] byArray, long l, long l2) throws ProxyCodecException {
        ProxyCodec.Source source = new ProxyCodec.Source(byArray, 0, byArray.length);
        int n = source.u8();
        if (n > 1) {
            throw new ProxyCodecException("Invalid movement request flag");
        }
        Object object = proxyCodec.decodeNestedFrom(source);
        if (object != null && proxyCodec.classOf((Object)object).id != 240) {
            throw new ProxyCodecException("Movement surface is not a GUID");
        }
        int n2 = source.pos;
        Object object2 = proxyCodec.decodeNestedFrom(source);
        int n3 = source.pos;
        if (object2 != null && proxyCodec.classOf((Object)object2).id != 125) {
            throw new ProxyCodecException("Movement position is not positional data");
        }
        Object object3 = proxyCodec.decodeNestedFrom(source);
        if (object3 != null && proxyCodec.classOf((Object)object3).id != 125) {
            throw new ProxyCodecException("Movement surface pose is not positional data");
        }
        if (object == null != (object3 == null) || object != null && object2 == null || source.remaining() != 0) {
            throw new ProxyCodecException("Incomplete or trailing movement surface data");
        }
        byte[] byArray2 = new byte[1 + n3 - n2];
        byArray2[0] = byArray[0];
        System.arraycopy(byArray, n2, byArray2, 1, n3 - n2);
        proxyCodec.decode(799, byArray2, new long[]{l, l2});
        return byArray2;
    }

    public static byte[] translate(ProxyCodec proxyCodec, byte[] byArray, long l, long l2) throws Exception {
        proxyCodec.decode(50, byArray, new long[]{l, l2});
        ProxyCodec.Source source = new ProxyCodec.Source(byArray, 0, byArray.length);
        source.u8();
        int n = source.i32();
        if ((n & 1) == 0) {
            return byArray;
        }
        if (root == null) {
            root = Class.forName("DfRoa64BankExtension").getMethod("root", Long.TYPE);
        }
        long l3 = (Long)root.invoke(null, l);
        return Roa64PlayerObjects.extend(proxyCodec, byArray, l, l2, l3);
    }

    public static byte[] extend(ProxyCodec proxyCodec, byte[] byArray, long l, long l2, long l3) throws ProxyCodecException {
        proxyCodec.decode(50, byArray, new long[]{l, l2});
        ProxyCodec.Source source = new ProxyCodec.Source(byArray, 0, byArray.length);
        source.u8();
        int n = source.i32();
        if ((n & 1) == 0) {
            return byArray;
        }
        if (l3 == 0L) {
            throw new ProxyCodecException("RoA bank extension must be a real allocated object");
        }
        if ((n & 9) != 0) {
            source.i32();
        }
        if ((n & 3) != 0) {
            source.i32();
        }
        byte[] byArray2 = proxyCodec.encodeNested(proxyCodec.table().newGuid(l3));
        byte[] byArray3 = new byte[byArray.length + byArray2.length];
        System.arraycopy(byArray, 0, byArray3, 0, source.pos);
        System.arraycopy(byArray2, 0, byArray3, source.pos, byArray2.length);
        System.arraycopy(byArray, source.pos, byArray3, source.pos + byArray2.length, byArray.length - source.pos);
        return byArray3;
    }

    static {
        notedStates = new HashSet<String>();
    }
}

