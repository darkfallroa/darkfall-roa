// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public final class rmk {
    public static final float G = 9.80665f;

    private rmk() {
    }

    public static float bfp(float f) {
        return 2.0f * f * 9.80665f;
    }

    public static SFVector3 aab(SFVector3 sFVector3, SFVector3 sFVector32, float f, float f2) {
        return new SFVector3(sFVector3.x + sFVector32.x * f2, sFVector3.y + sFVector32.y * f2 - 0.5f * f * f2 * f2, sFVector3.z + sFVector32.z * f2);
    }

    public static float aak(float f, float f2, float f3, float f4) {
        if (!(f > 0.0f) || !(f3 > 0.0f)) {
            return Float.NaN;
        }
        if (f4 <= 1.0E-6f) {
            return (float)Math.atan2(f2, f);
        }
        double d = (double)f3 * (double)f3;
        double d2 = d * d - (double)f4 * ((double)f4 * (double)f * (double)f + 2.0 * (double)f2 * d);
        if (d2 < 0.0) {
            return Float.NaN;
        }
        return (float)Math.atan((d - Math.sqrt(d2)) / ((double)f4 * (double)f));
    }

    public static float abp(float f, float f2, float f3) {
        double d = (double)f2 * (double)f2 - 2.0 * (double)f3 * (double)f;
        if (!(d > 0.0)) {
            return Float.NaN;
        }
        return (float)Math.atan((double)f2 / Math.sqrt(d));
    }

    public static float aaw(SFVector3 sFVector3, float f) {
        double d = Math.sqrt((double)sFVector3.x * (double)sFVector3.x + (double)sFVector3.z * (double)sFVector3.z);
        if (d < 1.0E-4) {
            return Float.POSITIVE_INFINITY;
        }
        return (float)((double)f / d);
    }
}

