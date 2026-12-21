// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rqj {
    public static final String cpvp = "building/all/harbour_new/harbour_new_platform_medium_03.xml";
    public static final String cpvq = "building/all/harbour_new/harbour_new_wooden_ladder_01.xml";
    public static final double cpvr = 1.2;
    public static final double cpvs = 6.5;
    public static final double cpvt = 6.734;
    public static final double cpvu = -0.2;
    public static final double cpvv = -0.1;
    public static final int cpvw = 2;
    public static final double cpvx = 0.0;
    public static final double cpvy = 0.5;
    public static final double cpvz = 0.5;
    public static final double cpwa = 0.3;
    public static final double cpwb = 25.5;
    public static final double cpwc = 0.3;
    public static final double cpwd = 1.5;
    public static final double cpwe = 30.0;
    public static final double cpwf = 1.0;
    public static final double cpwg = 1.5;
    public static final double cpwh = 1.0;
    public static final double cpwi = 0.3;
    private static final double[][] cpwj = new double[][]{{-4.1, 1.333, 7.3}, {4.4, 1.413, 6.95}};
    private static final String[] cpwk = new String[]{"N-west", "N-east"};

    private rqj() {
    }

    public static double[] fiv(int n) {
        if (n < 0 || n >= 2) {
            throw new IllegalArgumentException("platform ladder " + n + " (there are 2)");
        }
        return (double[])cpwj[n].clone();
    }

    public static String fiw(int n) {
        return n >= 0 && n < 2 ? cpwk[n] : "?";
    }
}

