// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rkd {
    private rkd() {
    }

    public static float aaa(int n, float f, int n2) {
        int n3 = Math.max(0, n);
        if (n3 >= n2) {
            return 0.0f;
        }
        return (float)Math.pow(f, n3);
    }

    public static int abu(int n, float f) {
        if (n <= 0 || f <= 0.0f) {
            return 0;
        }
        return Math.round((float)n * f);
    }
}

