// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.proxy;

import dfhost.proxy.ProxyCodec;
import dfhost.proxy.ProxyCodecException;
import dfhost.proxy.ProxyTable;

public final class Roa64WorldEntry {
    public static final int PROXY_ID = 411;

    private Roa64WorldEntry() {
    }

    public static byte[] translate(ProxyCodec proxyCodec, byte[] byArray, long l, long l2) throws ProxyCodecException {
        String[] stringArray = new String[]{"iIU", "iIV", "M", "OO", "iIW", "jse", "iIT", "kT", "cV", "aCl", "acH", "ehR", "hbt"};
        ProxyTable.ProxyClass proxyClass = proxyCodec.table().byId(411);
        if (proxyClass == null || proxyClass.payload().length != stringArray.length) {
            throw new ProxyCodecException("Unsupported baseline world-entry catalog");
        }
        for (int i = 0; i < stringArray.length; ++i) {
            if (stringArray[i].equals(proxyClass.payload()[i].name)) continue;
            throw new ProxyCodecException("Unsupported baseline world-entry field at " + i);
        }
        proxyCodec.decode(411, byArray, new long[]{l, l2});
        ProxyCodec.Source source = new ProxyCodec.Source(byArray, 0, byArray.length);
        ProxyCodec.readString(source);
        ProxyCodec.readString(source);
        source.i32();
        ProxyCodec.readString(source);
        ProxyCodec.readString(source);
        source.u8();
        source.u8();
        int n = source.pos;
        byte[] byArray2 = new byte[byArray.length + 3];
        System.arraycopy(byArray, 0, byArray2, 0, n);
        System.arraycopy(byArray, n, byArray2, n + 3, byArray.length - n);
        return byArray2;
    }
}

