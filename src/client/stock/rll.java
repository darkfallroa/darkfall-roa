// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rll {
    private static rlm[] cnsz = new rlm[0];
    private static String cnta = "";
    public static final nfo cntb = new nfo();
    private static String cljg = "";

    private rll() {
    }

    public static void aaa(rlm[] rlmArray, String string, String string2) {
        cnsz = rlmArray == null ? new rlm[]{} : rlmArray;
        cnta = string == null ? "" : string;
        cljg = string2 == null ? "" : string2;
        cntb.say();
    }

    public static rlm[] wyu() {
        return (rlm[])cnsz.clone();
    }

    public static String wyv() {
        return cnta;
    }

    public static boolean cgr(String string) {
        return rll.ckw(string) != null;
    }

    public static String ckv(String string) {
        rlm rlm2 = rll.ckw(string);
        return rlm2 == null ? "" : rlm2.cntd;
    }

    private static rlm ckw(String string) {
        if (string == null) {
            return null;
        }
        for (rlm rlm2 : cnsz) {
            if (rlm2 == null || !string.equals(rlm2.cntc)) continue;
            return rlm2;
        }
        return null;
    }
}

