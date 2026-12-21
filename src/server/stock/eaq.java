// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class eaq {
    public static final int fcv = 240;
    public static final int fcw = 241;
    public static final int fcx = 242;
    public static final int fcy = 308;
    public static final int fcz = 309;
    private static final adg[] fcA = new adg[]{new adg(240, "MOUSE BUTTON 0"), new adg(241, "MOUSE BUTTON 1"), new adg(242, "MOUSE BUTTON 2"), new adg(308, "MOUSE WHEEL UP"), new adg(309, "MOUSE WHEEL DOWN")};

    private eaq() {
    }

    public static int hK(String string) {
        assert (string != null);
        for (int i2 = 0; i2 < fcA.length; ++i2) {
            if (!eaq.fcA[i2].ajw.equalsIgnoreCase(string)) continue;
            return eaq.fcA[i2].ScanCode;
        }
        return ggw.hK(string);
    }

    public static String pL(int n2) {
        for (int i2 = 0; i2 < fcA.length; ++i2) {
            if (eaq.fcA[i2].ScanCode != n2) continue;
            return eaq.fcA[i2].ajw;
        }
        return ggw.pL(n2);
    }

    public static String pM(int n2) {
        String string = eaq.pL(n2);
        if (string == null) {
            return "0x" + Integer.toHexString(n2);
        }
        return string;
    }
}

