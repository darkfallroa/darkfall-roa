// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gas {
    public static final int SIN_LERP = 0;
    public static final int LN_EXP_LERP = 1;
    public static final int RANDOM_LERP = 2;

    private gas() {
    }

    public static float q(int n2, float f2) {
        if (Float.isNaN(f2)) {
            return 0.0f;
        }
        if (Float.isInfinite(f2)) {
            return 0.0f;
        }
        switch (n2) {
            case 0: {
                return (float)Math.abs(Math.sin(f2));
            }
            case 1: {
                if (f2 <= Float.MIN_VALUE) {
                    return 0.0f;
                }
                return (float)Math.abs(Math.sin(Math.abs(Math.log(f2) * Math.abs(Math.sin(f2)))));
            }
            case 2: {
                return (float)Math.random();
            }
        }
        dkh.c(5, "SFEffectLerper", "getEffectLerp() Unknown");
        return (float)Math.random();
    }

    public static float r(int n2, float f2) {
        if (Float.isNaN(f2)) {
            return 0.0f;
        }
        if (Float.isInfinite(f2)) {
            return 0.0f;
        }
        switch (n2) {
            case 0: {
                return (float)Math.asin(f2);
            }
        }
        return 0.0f;
    }
}

