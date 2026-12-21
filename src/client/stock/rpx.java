// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rpx {
    public static final int cppm = 0;
    public static final int cppn = 1;
    public static final int cppo = 2;
    public static final int cppp = 3;
    public static final double cppq = 1.5;

    private rpx() {
    }

    public static int aab(rqy rqy2, int n) {
        if (rqy2 == null || !rqy2.xms()) {
            return 0;
        }
        return rqy2.fjl(n);
    }

    public static int[] aaa(rqy rqy2, rqy rqy3) {
        int[] nArray = new int[3];
        for (int i = 0; i < nArray.length; ++i) {
            int n;
            int n2 = rpx.aab(rqy2, i);
            nArray[i] = n2 == (n = rpx.aab(rqy3, i)) ? 0 : (n2 == 0 ? 1 : (n == 0 ? 3 : 2));
        }
        return nArray;
    }

    public static boolean aab(rqy rqy2, rqy rqy3) {
        if (rqy2 == null || rqy3 == null) {
            return false;
        }
        int n = rqy2.ele();
        return (n == 2 || n == 3) && rqy3.ele() == 4 && rqy3.xnq() == 1;
    }

    public static boolean aaa(rqy rqy2) {
        return rqy2 != null;
    }

    public static float aae(boolean bl, double d) {
        if (!bl) {
            return 1.0f;
        }
        float f = (float)Math.max(0.0, Math.min(1.0, d / 1.5));
        return f * f * (3.0f - 2.0f * f);
    }

    public static float aaa(rqy rqy2, int n, float f) {
        float f2 = rqy2 == null ? 0.15f : (rqy2.fjn(n) ? 0.9f : (rqy2.fjm(n) != 0 ? 0.15f + 0.85f * (float)rqy2.fhv(n) / 100.0f : (rqy2.fjl(n) != 0 ? 0.35f : 0.15f)));
        if (f > 0.0f) {
            f2 = Math.max(f2, 0.4f + 0.6f * Math.min(1.0f, f));
        }
        return f2;
    }
}

