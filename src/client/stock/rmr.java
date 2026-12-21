// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public final class rmr {
    public static final float cofk = 1.0f;
    public static final float cofl = 2.0f;
    public static final float cofm = 0.02f;
    public static final float cofn = 1.0f;
    public static final float cofo = 0.0015f;
    private static final SFVector3 cofp = new SFVector3(0.0f, 0.0f, 1.0f);
    private static final float cofq;
    private static final float cofr;

    private rmr() {
    }

    public static float xco() {
        return cofq;
    }

    public static float xcp() {
        return cofr;
    }

    public static float[] aab(nir nir2, SFVector3 sFVector3) {
        nir nir3 = new nir(nir2);
        nir3.sho();
        SFVector3 sFVector32 = nir3.akc(new SFVector3(sFVector3));
        float f = (float)Math.atan2(sFVector32.x, sFVector32.z) * cofq;
        float f2 = (float)Math.atan2(sFVector32.y, Math.sqrt((double)sFVector32.x * (double)sFVector32.x + (double)sFVector32.z * (double)sFVector32.z)) * cofr;
        return new float[]{f, f2};
    }

    public static rms aaa(SFVector3 sFVector3, SFVector3 sFVector32, rmq rmq2) {
        return rmr.aaa(sFVector3, sFVector32, rmq2, cofp);
    }

    public static rms aaa(SFVector3 sFVector3, SFVector3 sFVector32, rmq rmq2, SFVector3 sFVector33) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6 = sFVector32.x - sFVector3.x;
        float f7 = sFVector32.y - sFVector3.y;
        float f8 = sFVector32.z - sFVector3.z;
        boolean bl = !Float.isNaN(f6) && !Float.isNaN(f7) && !Float.isNaN(f8) && !Float.isInfinite(f6) && !Float.isInfinite(f7) && !Float.isInfinite(f8);
        float f9 = f5 = bl ? (float)Math.sqrt((double)f6 * (double)f6 + (double)f8 * (double)f8) : 0.0f;
        if (bl && f5 >= 1.0f) {
            f4 = f6 / f5;
            f3 = f8 / f5;
        } else {
            float f10 = sFVector33 != null ? sFVector33.x : 0.0f;
            f2 = sFVector33 != null ? sFVector33.z : 1.0f;
            f = (float)Math.sqrt((double)f10 * (double)f10 + (double)f2 * (double)f2);
            f4 = f > 1.0E-4f ? f10 / f : 0.0f;
            f3 = f > 1.0E-4f ? f2 / f : 1.0f;
        }
        boolean bl2 = true;
        if (!bl) {
            f2 = 0.0f;
            bl2 = false;
        } else if (f5 < 1.0f) {
            f2 = (float)Math.atan2(f7, 1.0);
            bl2 = false;
        } else {
            if (rmq2.cofi > 0.0f && f5 > rmq2.cofi) {
                f5 = Math.max(1.0f, rmq2.cofi - Math.max(1.0f, 0.02f * rmq2.cofi));
                bl2 = false;
            }
            if (Float.isNaN(f2 = rmk.aak(f5, f7, rmq2.cofg, rmq2.xcn()))) {
                bl2 = false;
                f2 = rmk.abp(f7, rmq2.cofg, rmq2.xcn());
                if (Float.isNaN(f2)) {
                    f2 = 0.7853982f;
                }
            }
        }
        f = (float)Math.cos(f2);
        return new rms(new SFVector3(f4 * f, (float)Math.sin(f2), f3 * f), bl2);
    }

    public static nir aaa(nir nir2, SFVector3 sFVector3, float f, float f2) {
        nir nir3 = new nir(new SFVector3(f + sFVector3.x, f2 + sFVector3.y, sFVector3.z));
        nir nir4 = nir.aac(nir3, nir2);
        nir4.normalize();
        return nir4;
    }

    public static float[] aaa(nso nso2, nir nir2, SFVector3 sFVector3) {
        float[] fArray = rmr.aab(nir2, sFVector3);
        if (nso2.xzp() && Math.abs(fArray[0]) < 0.0015f && Math.abs(fArray[1]) < 0.0015f) {
            return fArray;
        }
        nso2.acy(nso2.svf() + fArray[0], nso2.svg() + fArray[1]);
        return fArray;
    }

    public static nir aaa(nir nir2, float f) {
        nir nir3 = new nir(new SFVector3(f, 0.0f, 0.0f));
        nir nir4 = nir.aac(nir3, nir2);
        nir4.normalize();
        return nir4;
    }

    public static int aaa(boolean bl, boolean bl2, boolean bl3, SFVector3 sFVector3, SFVector3 sFVector32, float f) {
        float f2;
        float f3;
        float f4;
        float f5;
        if (!bl) {
            return 0;
        }
        if (sFVector3 != null && sFVector32 != null && (f5 = sFVector3.x - sFVector32.x) * f5 + (f4 = sFVector3.y - sFVector32.y) * f4 + (f3 = sFVector3.z - sFVector32.z) * f3 <= (f2 = Math.max(f, 2.0f)) * f2) {
            return 1;
        }
        return !bl2 || bl3 ? 2 : 0;
    }

    static {
        SFVector3 sFVector3 = new nir(new SFVector3(0.0f, 0.1f, 0.0f)).akc(new SFVector3(cofp));
        SFVector3 sFVector32 = new nir(new SFVector3(0.1f, 0.0f, 0.0f)).akc(new SFVector3(cofp));
        cofq = sFVector3.x >= 0.0f ? 1.0f : -1.0f;
        cofr = sFVector32.y >= 0.0f ? 1.0f : -1.0f;
    }
}

