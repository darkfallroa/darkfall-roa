// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rrh {
    public static final float[] cqhm = new float[]{1.0f, 0.82f, 0.25f};

    private rrh() {
    }

    public static String fkb(int n) {
        int n2 = Math.max(0, n);
        int n3 = n2 / 60;
        int n4 = n2 % 60;
        return n3 + ":" + (n4 < 10 ? "0" : "") + n4;
    }

    public static String aod(double d) {
        long l;
        long l2 = l = Double.isNaN(d) ? 0L : Math.round(d * 10.0);
        if (l == 0L) {
            return "0/s";
        }
        String string = l > 0L ? "+" : "-";
        long l3 = Math.abs(l);
        String string2 = l3 % 10L == 0L ? Long.toString(l3 / 10L) : l3 / 10L + "." + l3 % 10L;
        return string + string2 + "/s";
    }

    public static String aoe(double d) {
        return Long.toString(Math.max(0L, Math.round(d)));
    }

    public static float apq(int n, int n2) {
        if (n2 <= 0) {
            return 0.0f;
        }
        return Math.max(0.0f, Math.min(1.0f, (float)n / (float)n2));
    }

    public static boolean aaa(int n, double d, int n2, int n3) {
        boolean bl = n == 2 || n == 3;
        return bl && n3 > n2 && n2 > 0 && d > (double)n2;
    }

    public static float aae(double d, int n) {
        if (n <= 0 || Double.isNaN(d)) {
            return 0.0f;
        }
        return (float)Math.max(0.0, Math.min(1.0, d / (double)n));
    }

    public static String aaa(rqy rqy2, int n, String string, String string2) {
        return rrh.aaa(rqy2, n, string, string2, null);
    }

    public static String aaa(rqy rqy2, int n, String string, String string2, rri rri2) {
        String string3;
        rrq rrq2;
        if (n == 0) {
            return string;
        }
        rrq rrq3 = rrq2 = rqy2 == null ? null : rqy2.fjo(n);
        if (rrq2 == null) {
            return string2;
        }
        if (!rrq2.isClan() && rri2 != null && (string3 = rri2.nameOf(rrq2.xqe())) != null && string3.length() > 0) {
            return string3;
        }
        if (rrq2.getDisplayName().length() == 0) {
            return string2;
        }
        return rrq2.getDisplayName();
    }
}

