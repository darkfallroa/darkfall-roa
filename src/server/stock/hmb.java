// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFOutSocket$OutSocketTypes;

public class hmb
extends byh {
    private static final gva[] ipj = new gva[]{new gva(SFOutSocket$OutSocketTypes.CLIENT, "Client", 10002, 10004), new gva(SFOutSocket$OutSocketTypes.ATTRIBUTEINFOHARVESTER, "AttributeInfoHarvester", 10010, 10015), new gva(SFOutSocket$OutSocketTypes.FUNCTIONGENERATOR, "FunctionGenerator", 10020, 10025), new gva(SFOutSocket$OutSocketTypes.SPENETESTER, "SpeneTester", 10030, 10035), new gva(SFOutSocket$OutSocketTypes.STANDALONE, "Standalone", 10006, 10008), new gva(SFOutSocket$OutSocketTypes.XMLEDITOR, "XMLEditor", 10040, 10045), new gva(SFOutSocket$OutSocketTypes.DEV_SERVER_1, "Dev Server 1", 10100, 10100), new gva(SFOutSocket$OutSocketTypes.DEV_SERVER_2, "Dev Server 2", 10100, 10150), new gva(SFOutSocket$OutSocketTypes.DEV_SERVER_3, "Dev Server 3", 10100, 10200)};

    public hmb(int n2, int n3) {
        super(n2, n3);
    }

    public hmb(SFOutSocket$OutSocketTypes sFOutSocket$OutSocketTypes) {
        super(hmb.b(sFOutSocket$OutSocketTypes), hmb.c(sFOutSocket$OutSocketTypes));
    }

    public static final int b(SFOutSocket$OutSocketTypes sFOutSocket$OutSocketTypes) {
        gva gva2 = hmb.d(sFOutSocket$OutSocketTypes);
        if (gva2 == null) {
            return -1;
        }
        return gva2.doX;
    }

    public static final String zJ(int n2) {
        for (int i2 = 0; i2 < ipj.length; ++i2) {
            if (hmb.ipj[i2].doY != n2) continue;
            return hmb.ipj[i2].Name;
        }
        return null;
    }

    public static final String[] bsy() {
        String[] stringArray = new String[ipj.length];
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            stringArray[i2] = hmb.ipj[i2].Name;
        }
        return stringArray;
    }

    public static final int zK(int n2) {
        if (n2 < 0 || n2 >= ipj.length) {
            return -1;
        }
        return hmb.c(SFOutSocket$OutSocketTypes.values()[n2]);
    }

    public static final int c(SFOutSocket$OutSocketTypes sFOutSocket$OutSocketTypes) {
        gva gva2 = hmb.d(sFOutSocket$OutSocketTypes);
        if (gva2 == null) {
            return -1;
        }
        return gva2.doY;
    }

    private static final gva d(SFOutSocket$OutSocketTypes sFOutSocket$OutSocketTypes) {
        if (sFOutSocket$OutSocketTypes == null) {
            return null;
        }
        return ipj[sFOutSocket$OutSocketTypes.ordinal()];
    }

    public void log(int n2, String string, String string2) {
        long l2 = System.currentTimeMillis();
        byte[] byArray = new byte[8];
        for (int i2 = 0; i2 < byArray.length; ++i2) {
            byArray[i2] = (byte)(l2 >> 8 * i2 & 0xFFL);
        }
        byte[] byArray2 = new byte[4];
        byte[] byArray3 = new byte[8];
        byte[] byArray4 = string.getBytes();
        byte[] byArray5 = string2.getBytes();
        byte[] byArray6 = new byte[21 + byArray4.length + 1 + byArray5.length + 1];
        byArray6[0] = (byte)n2;
        System.arraycopy(byArray, 0, byArray6, 1, byArray.length);
        System.arraycopy(byArray2, 0, byArray6, 9, byArray2.length);
        System.arraycopy(byArray3, 0, byArray6, 13, byArray3.length);
        System.arraycopy(byArray4, 0, byArray6, 21, byArray4.length);
        int n3 = 21 + byArray4.length;
        byArray6[n3] = 0;
        System.arraycopy(byArray5, 0, byArray6, ++n3, byArray5.length);
        byArray6[byArray6.length - 1] = 0;
        this.a(byArray6);
    }
}

