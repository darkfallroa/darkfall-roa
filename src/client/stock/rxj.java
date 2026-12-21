// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rxj {
    private static final double csxh = 3600.0;

    private rxj() {
    }

    public static String aag(double d, boolean bl) {
        if (d >= 3600.0) {
            int n = (int)d;
            return n / 3600 + "h " + n % 3600 / 60 + "m";
        }
        if (bl) {
            return Integer.toString((int)d);
        }
        Object object = Integer.toString((int)(d / 60.0));
        Object object2 = Integer.toString((int)(d % 60.0));
        if (((String)object).length() == 1) {
            object = "0" + (String)object;
        }
        if (((String)object2).length() == 1) {
            object2 = "0" + (String)object2;
        }
        return (String)object + ":" + (String)object2;
    }
}

