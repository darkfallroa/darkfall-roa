// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public final class rnm {
    public static final float coph = 35.0f;
    public static final float copi = 3.5f;
    public static final float copj = 3.0f;
    private static final float copk = 70.0f;

    private rnm() {
    }

    public static SFVector3 aad(SFVector3 sFVector3, SFVector3 sFVector32, float f, float f2) {
        return rnm.aaa(sFVector3, sFVector32, f, f2, 3.5f, 3.0f);
    }

    public static SFVector3 aaa(SFVector3 sFVector3, SFVector3 sFVector32, float f, float f2, float f3, float f4) {
        for (float f5 = f; f5 <= 70.0f; f5 += 1.0f) {
            SFVector3 sFVector33 = rnm.aae(sFVector3, sFVector32, f5, f2);
            if (sFVector33 == null) continue;
            if (f3 <= 0.0f || f4 <= 0.0f) {
                return sFVector33;
            }
            if (!(rnm.aax(sFVector33, f4) >= f3)) continue;
            return sFVector33;
        }
        return null;
    }

    public static float aax(SFVector3 sFVector3, float f) {
        if (sFVector3 == null) {
            return 0.0f;
        }
        float f2 = (float)Math.sqrt(sFVector3.x * sFVector3.x + sFVector3.z * sFVector3.z);
        if (f2 <= 0.0f) {
            return 0.0f;
        }
        float f3 = f / f2;
        return sFVector3.y * f3 + -5.0f * f3 * f3;
    }

    public static SFVector3 aae(SFVector3 sFVector3, SFVector3 sFVector32, float f, float f2) {
        if (sFVector3 == null || sFVector32 == null) {
            return null;
        }
        float f3 = sFVector32.x - sFVector3.x;
        float f4 = sFVector32.z - sFVector3.z;
        float f5 = (float)Math.sqrt(f3 * f3 + f4 * f4);
        if (f5 <= f2 + 1.0f) {
            return null;
        }
        float f6 = f5 - f2;
        float f7 = sFVector32.y - sFVector3.y;
        float f8 = (float)Math.toRadians(f);
        float f9 = (float)Math.cos(f8);
        float f10 = (float)Math.sin(f8);
        float f11 = (float)Math.tan(f8);
        float f12 = 2.0f * f9 * f9 * (f7 - f6 * f11);
        if (f12 >= 0.0f) {
            return null;
        }
        float f13 = -10.0f * f6 * f6 / f12;
        if (f13 <= 0.0f) {
            return null;
        }
        float f14 = (float)Math.sqrt(f13);
        float f15 = f14 * f9 / f5;
        return new SFVector3(f3 * f15, f14 * f10, f4 * f15);
    }

    public static float aae(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33) {
        if (sFVector3 == null || sFVector32 == null || sFVector33 == null) {
            return 0.0f;
        }
        float f = sFVector33.x - sFVector32.x;
        float f2 = sFVector33.z - sFVector32.z;
        float f3 = (float)Math.sqrt(f * f + f2 * f2);
        float f4 = (float)Math.sqrt(sFVector3.x * sFVector3.x + sFVector3.z * sFVector3.z);
        return f4 > 0.0f ? f3 / f4 : 0.0f;
    }
}

