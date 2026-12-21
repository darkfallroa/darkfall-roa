// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util;

import spenefett.util.SFOutSocket$OutSocketTypes;

public class SFOutSocket
extends nhf {
    private static final nhx[] btji = new nhx[]{new nhx(SFOutSocket$OutSocketTypes.CLIENT, "Client", 10002, 10004), new nhx(SFOutSocket$OutSocketTypes.ATTRIBUTEINFOHARVESTER, "AttributeInfoHarvester", 10010, 10015), new nhx(SFOutSocket$OutSocketTypes.FUNCTIONGENERATOR, "FunctionGenerator", 10020, 10025), new nhx(SFOutSocket$OutSocketTypes.SPENETESTER, "SpeneTester", 10030, 10035), new nhx(SFOutSocket$OutSocketTypes.STANDALONE, "Standalone", 10006, 10008), new nhx(SFOutSocket$OutSocketTypes.XMLEDITOR, "XMLEditor", 10040, 10045), new nhx(SFOutSocket$OutSocketTypes.DEV_SERVER_1, "Dev Server 1", 10100, 10100), new nhx(SFOutSocket$OutSocketTypes.DEV_SERVER_2, "Dev Server 2", 10100, 10150), new nhx(SFOutSocket$OutSocketTypes.DEV_SERVER_3, "Dev Server 3", 10100, 10200)};

    public SFOutSocket(int n, int n2) {
        super(n, n2);
    }

    public SFOutSocket(SFOutSocket$OutSocketTypes sFOutSocket$OutSocketTypes) {
        super(SFOutSocket.aab(sFOutSocket$OutSocketTypes), SFOutSocket.aac(sFOutSocket$OutSocketTypes));
    }

    public static final int aab(SFOutSocket$OutSocketTypes sFOutSocket$OutSocketTypes) {
        nhx nhx2 = SFOutSocket.aad(sFOutSocket$OutSocketTypes);
        if (nhx2 == null) {
            return -1;
        }
        return nhx2.bthz;
    }

    public static final String dxr(int n) {
        for (int i = 0; i < btji.length; ++i) {
            if (SFOutSocket.btji[i].bnwe != n) continue;
            return SFOutSocket.btji[i].Name;
        }
        return null;
    }

    public static final String[] sgz() {
        String[] stringArray = new String[btji.length];
        for (int i = 0; i < stringArray.length; ++i) {
            stringArray[i] = SFOutSocket.btji[i].Name;
        }
        return stringArray;
    }

    public static final int dxs(int n) {
        if (n < 0 || n >= btji.length) {
            return -1;
        }
        return SFOutSocket.aac(SFOutSocket$OutSocketTypes.values()[n]);
    }

    public static final int aac(SFOutSocket$OutSocketTypes sFOutSocket$OutSocketTypes) {
        nhx nhx2 = SFOutSocket.aad(sFOutSocket$OutSocketTypes);
        if (nhx2 == null) {
            return -1;
        }
        return nhx2.bnwe;
    }

    private static final nhx aad(SFOutSocket$OutSocketTypes sFOutSocket$OutSocketTypes) {
        if (sFOutSocket$OutSocketTypes == null) {
            return null;
        }
        return btji[sFOutSocket$OutSocketTypes.ordinal()];
    }

    public void log(int n, String string, String string2) {
        long l = System.currentTimeMillis();
        byte[] byArray = new byte[8];
        for (int i = 0; i < byArray.length; ++i) {
            byArray[i] = (byte)(l >> 8 * i & 0xFFL);
        }
        byte[] byArray2 = new byte[4];
        byte[] byArray3 = new byte[8];
        byte[] byArray4 = string.getBytes();
        byte[] byArray5 = string2.getBytes();
        byte[] byArray6 = new byte[21 + byArray4.length + 1 + byArray5.length + 1];
        byArray6[0] = (byte)n;
        System.arraycopy(byArray, 0, byArray6, 1, byArray.length);
        System.arraycopy(byArray2, 0, byArray6, 9, byArray2.length);
        System.arraycopy(byArray3, 0, byArray6, 13, byArray3.length);
        System.arraycopy(byArray4, 0, byArray6, 21, byArray4.length);
        int n2 = 21 + byArray4.length;
        byArray6[n2] = 0;
        System.arraycopy(byArray5, 0, byArray6, ++n2, byArray5.length);
        byArray6[byArray6.length - 1] = 0;
        this.aab(byArray6);
    }
}

