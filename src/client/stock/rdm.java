// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public final class rdm {
    public static final float wfe = 1.0f;
    public static final float wfm = 3.0f;
    public static final float balg = 0.25f;

    private rdm() {
    }

    public static SFVector3 aml(SFVector3 sFVector3) {
        return rdm.aaa(sFVector3, (float)Math.random(), (float)Math.random());
    }

    public static SFVector3 aaa(SFVector3 sFVector3, float f, float f2) {
        if (sFVector3 == null) {
            return null;
        }
        float f3 = 1.0f + rdm.bcz(f) * 2.0f;
        double d = (double)rdm.bcz(f2) * 2.0 * Math.PI;
        SFVector3 sFVector32 = sFVector3.createCopy();
        sFVector32.x += (float)((double)f3 * Math.cos(d));
        sFVector32.y += 0.25f;
        sFVector32.z += (float)((double)f3 * Math.sin(d));
        return sFVector32;
    }

    private static float bcz(float f) {
        if (f < 0.0f) {
            return 0.0f;
        }
        if (f > 1.0f) {
            return 1.0f;
        }
        return f;
    }
}

