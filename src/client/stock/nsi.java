// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nsi {
    public static final int bvmj = 0;
    public static final int bvmk = 1;
    public static final int bvml = 2;

    private nsi() {
    }

    public static float abj(int n, float f) {
        if (Float.isNaN(f)) {
            return 0.0f;
        }
        if (Float.isInfinite(f)) {
            return 0.0f;
        }
        switch (n) {
            case 0: {
                return (float)Math.abs(Math.sin(f));
            }
            case 1: {
                if (f <= Float.MIN_VALUE) {
                    return 0.0f;
                }
                return (float)Math.abs(Math.sin(Math.abs(Math.log(f) * Math.abs(Math.sin(f)))));
            }
            case 2: {
                return (float)Math.random();
            }
        }
        nhv.aav(5, "SFEffectLerper", "getEffectLerp() Unknown");
        return (float)Math.random();
    }

    public static float abk(int n, float f) {
        if (Float.isNaN(f)) {
            return 0.0f;
        }
        if (Float.isInfinite(f)) {
            return 0.0f;
        }
        switch (n) {
            case 0: {
                return (float)Math.asin(f);
            }
        }
        return 0.0f;
    }
}

