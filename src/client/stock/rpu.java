// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rpu {
    public static final float[] cpoi = new float[]{1.0f, 0.15f, 0.1f};
    public static final float[] cpoj = new float[]{1.0f, 0.55f, 0.12f};
    public static final float[] cpok = new float[]{1.0f, 0.8f, 0.3f};
    public static final float[] cpol = new float[]{1.0f, 0.95f, 0.75f};
    public static final int cpom = 0;
    public static final int cpon = 1;
    public static final int cpoo = 2;
    public static final int cpop = 3;
    public static final int cpoq = 3;

    private rpu() {
    }

    public static float[] aaa(rqy rqy2, int n) {
        if (rqy2 == null) {
            return rpk.aab(null);
        }
        switch (rqy2.ele()) {
            case 2: 
            case 3: {
                if (rqy2.fjn(n)) {
                    return (float[])cpoi.clone();
                }
                return rpk.aab(rqy2.fjp(n));
            }
        }
        return rpk.aab(rqy2.xnn());
    }

    public static int aaa(rqy rqy2, float f) {
        if (f >= 0.0f) {
            return 3;
        }
        if (rqy2 != null && rqy2.xov() != 0) {
            return rqy2.fjr(rqy2.xov()) >= 3 ? 2 : 1;
        }
        return 0;
    }

    public static float[] aaa(rqy rqy2, float f, float[] fArray) {
        return rpu.aaa(rpu.aaa(rqy2, f), rqy2, f, fArray);
    }

    public static float[] aaa(rqy rqy2, float f, float[] fArray, double d) {
        int n = rpu.aaa(rqy2, f);
        float[] fArray2 = rpu.aaa(n, rqy2, f, fArray);
        return new float[]{fArray2[0], fArray2[1], fArray2[2], switch (n) {
            case 3 -> 1.0f - 0.4f * f;
            case 2 -> {
                float var8_7 = rpu.aaq(d, 2.0);
                fArray2 = rpu.aaa(fArray2, 0.85f + 0.15f * var8_7);
                yield 0.7f + 0.3f * var8_7;
            }
            case 1 -> {
                float var8_8 = rpu.aaq(d, 1.0);
                fArray2 = rpu.aaa(fArray2, 0.75f + 0.25f * var8_8);
                yield 0.55f + 0.25f * var8_8;
            }
            default -> {
                float var8_9 = rpu.aaq(d, 0.5);
                fArray2 = rpu.aaa(fArray2, 0.9f + 0.1f * var8_9);
                yield 0.5f + 0.1f * var8_9;
            }
        }, 1.0f};
    }

    public static float[] aab(rqy rqy2, float f, float[] fArray, double d) {
        if (f >= 0.0f || rqy2 != null && rqy2.xms()) {
            float[] fArray2 = rpu.aaa(rqy2, f, fArray, d);
            return new float[]{fArray2[0], fArray2[1], fArray2[2], fArray2[4]};
        }
        return rpu.aaa(rqy2, d);
    }

    public static float[] aaa(rqy rqy2, double d) {
        float[] fArray = rpk.aab(rqy2 == null ? null : rqy2.xnn());
        int n = rqy2 == null ? 0 : rqy2.xot();
        float[] fArray2 = rpu.aab(fArray, cpok, rpu.fio(n));
        if (rqy2 != null && rqy2.xou()) {
            boolean bl = n == 6;
            fArray2 = rpu.aab(fArray2, cpol, 0.35f * rpu.aaq(d, bl ? 1.0 : 0.5));
        }
        return new float[]{fArray2[0], fArray2[1], fArray2[2], 1.0f};
    }

    public static float fio(int n) {
        switch (n) {
            case 1: {
                return 0.25f;
            }
            case 2: {
                return 0.45f;
            }
            case 3: {
                return 0.65f;
            }
            case 4: {
                return 0.85f;
            }
            case 5: 
            case 6: {
                return 1.0f;
            }
        }
        return 0.0f;
    }

    public static boolean aab(rqy rqy2, float f) {
        return f < 0.0f && (rqy2 == null || !rqy2.xms() && !rqy2.xou());
    }

    private static float[] aaa(int n, rqy rqy2, float f, float[] fArray) {
        switch (n) {
            case 3: {
                float f2 = Math.max(0.0f, Math.min(1.0f, (f - 0.3f) / 0.5f));
                return rpu.aab(cpol, fArray == null ? cpol : fArray, f2 * f2 * (3.0f - 2.0f * f2));
            }
            case 2: {
                return (float[])cpok.clone();
            }
            case 1: {
                return (float[])cpoj.clone();
            }
        }
        return rpk.aab(rqy2 == null ? null : rqy2.xnn());
    }

    private static float[] aab(float[] fArray, float[] fArray2, float f) {
        float f2 = f < 0.0f ? 0.0f : (f > 1.0f ? 1.0f : f);
        return new float[]{fArray[0] + (fArray2[0] - fArray[0]) * f2, fArray[1] + (fArray2[1] - fArray[1]) * f2, fArray[2] + (fArray2[2] - fArray[2]) * f2};
    }

    private static float[] aaa(float[] fArray, float f) {
        return new float[]{fArray[0] * f, fArray[1] * f, fArray[2] * f};
    }

    private static float aaq(double d, double d2) {
        return (float)(0.5 + 0.5 * Math.sin(Math.PI * 2 * d2 * d));
    }
}

