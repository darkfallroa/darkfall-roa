// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class qzp {
    public static final long ckkz = 86400000L;
    public static final float ckla = 0.05f;
    public static final float cklb = 0.5f;
    public static final float cklc = 1.0f;
    public static final float ckld = 0.01f;

    private qzp() {
    }

    public static long bcy(float f) {
        float f2 = f;
        if (!(f2 >= 0.05f)) {
            f2 = 0.05f;
        }
        return (long)(8.64E7f / f2);
    }

    public static long aaa(long l, long l2, float f) {
        return l - (long)((float)l2 * qzp.bcz(f));
    }

    public static long aab(long l, long l2, float f) {
        return l + (long)((float)l2 * (0.5f + 1.0f * qzp.bcz(f)));
    }

    public static long ado(long l) {
        return Math.min((long)((double)l * 0.35), 25920000L);
    }

    static float bcz(float f) {
        if (!(f > 0.0f)) {
            return 0.0f;
        }
        if (f > 1.0f) {
            return 1.0f;
        }
        return f;
    }
}

