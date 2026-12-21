// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public final class qdj {
    private static final double cdwz = Math.PI * 2;
    private static final float[] cdxa = new float[]{1.8f, 1.0f, 0.45f, 0.25f};
    private static final float[] cdxb = new float[]{110.0f, 55.0f, 36.0f, 29.0f};
    private static final float[] cdxc = new float[]{0.83f, 0.98f, 0.42f, -0.7f};
    private static final float[] cdxd = new float[]{0.55f, -0.17f, 0.91f, 0.72f};
    private static final float[] cdxe = new float[]{13.1f, 9.2f, 7.5f, 6.7f};
    private static final float[] cdxf = new float[]{0.55f, 0.6f, 0.75f, 0.8f};
    public static final float cjvb = 214.0f;
    public static final float cjvc = 1.5f;

    private qdj() {
    }

    public static float aaa(float f, float f2, double d, float f3) {
        if (f3 <= 0.001f) {
            return 0.0f;
        }
        double d2 = 0.0;
        for (int i = 0; i < 4; ++i) {
            double d3 = Math.PI * 2 / (double)cdxb[i];
            double d4 = d3 * (double)cdxe[i];
            double d5 = (d3 * (double)(cdxc[i] * f + cdxd[i] * f2) + d4 * d) % (Math.PI * 2);
            d2 += (double)cdxa[i] * Math.sin(d5);
        }
        return (float)(d2 * (double)f3);
    }

    public static float aab(float f, float f2, double d, float f3) {
        if (f3 <= 0.001f) {
            return 0.0f;
        }
        double d2 = 0.0;
        double d3 = 0.0;
        for (int i = 0; i < 4; ++i) {
            double d4 = Math.PI * 2 / (double)cdxb[i];
            double d5 = d4 * (double)cdxe[i];
            double d6 = (d4 * (double)(cdxc[i] * f + cdxd[i] * f2) + d5 * d) % (Math.PI * 2);
            double d7 = (double)cdxf[i] * (double)cdxa[i] * (double)f3;
            d2 += d7 * (double)cdxc[i] * Math.cos(d6);
            d3 += d7 * (double)cdxd[i] * Math.cos(d6);
        }
        return qdj.aaa((float)((double)f - d2), (float)((double)f2 - d3), d, f3);
    }

    public static boolean bej(float f) {
        return f < 214.0f || f > 215.5f;
    }

    public static float bek(float f) {
        return qdj.bej(f) ? 214.0f : f;
    }

    public static SFVector3 amc(SFVector3 sFVector3) {
        if (sFVector3 == null || !qdj.bej(sFVector3.y)) {
            return sFVector3;
        }
        return new SFVector3(sFVector3.x, 214.0f, sFVector3.z);
    }
}

