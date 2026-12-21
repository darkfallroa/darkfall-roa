// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class njk {
    public static final int btqc = 240;
    public static final int btqd = 241;
    public static final int btqe = 242;
    public static final int btqf = 308;
    public static final int btqg = 309;
    private static final njl[] btqh = new njl[]{new njl(240, "MOUSE BUTTON 0"), new njl(241, "MOUSE BUTTON 1"), new njl(242, "MOUSE BUTTON 2"), new njl(308, "MOUSE WHEEL UP"), new njl(309, "MOUSE WHEEL DOWN")};

    private njk() {
    }

    public static int bsw(String string) {
        assert (string != null);
        for (int i = 0; i < btqh.length; ++i) {
            if (!njk.btqh[i].btqk.equalsIgnoreCase(string)) continue;
            return njk.btqh[i].btqj;
        }
        return njm.bsw(string);
    }

    public static String dya(int n) {
        for (int i = 0; i < btqh.length; ++i) {
            if (njk.btqh[i].btqj != n) continue;
            return njk.btqh[i].btqk;
        }
        return njm.dya(n);
    }

    public static String dyb(int n) {
        String string = njk.dya(n);
        if (string == null) {
            return "0x" + Integer.toHexString(n);
        }
        return string;
    }
}

