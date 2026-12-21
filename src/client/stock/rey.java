// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rey {
    public static final float cmga = 1.0f;
    private static final float cmgb = 0.001f;
    private float cmgc = 1.0f;
    private float cmgd = 1.0f;
    private static final int cmge = 15;

    public static float bfd(float f) {
        if (Float.isNaN(f) || Float.isInfinite(f) || f <= 0.0f) {
            return 1.0f;
        }
        return f;
    }

    public static int bfe(float f) {
        float f2 = rey.bfd(f);
        if (f2 == 1.0f) {
            return 0;
        }
        int n = Math.max(1, Math.min(15, Math.round(f2 * 2.0f)));
        if (n == 2) {
            return 0;
        }
        return n << 10;
    }

    public static float evw(int n) {
        int n2 = (n & 0x3C00) >> 10;
        return n2 == 0 ? 1.0f : (float)n2 * 0.5f;
    }

    public static float aad(float f, boolean bl, int n) {
        if (!bl || !(f > 0.0f)) {
            return f;
        }
        return f * rey.evw(n);
    }

    public static boolean acl(float f, float f2) {
        return Math.abs(f - f2) > 0.001f;
    }

    public boolean acm(float f, float f2) {
        float f3 = rey.bfd(f2);
        boolean bl = rey.acl(f3, this.cmgd);
        this.cmgc = rey.bfd(f);
        this.cmgd = f3;
        return bl;
    }

    public float wnm() {
        return this.cmgc;
    }

    public float wnn() {
        return this.cmgd;
    }

    public boolean isActive() {
        return this.cmgc != 1.0f || this.cmgd != 1.0f;
    }

    public float bff(float f) {
        return f * this.cmgd;
    }
}

