// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.input.gamelogic.camera;

import java.util.List;
import spenefett.input.gamelogic.camera.SFCameraKeyframePath$Easing;
import spenefett.util.SFVector3;

public class SFCameraKeyframePath {
    public static final float ckww = 10.0f;
    public static final float ckwx = 0.1f;
    private final List ckwy = ner.rzj();
    private float Duration = 10.0f;
    private SFCameraKeyframePath$Easing ckwz = SFCameraKeyframePath$Easing.SMOOTH;
    private boolean aits = false;

    public void aaa(rbq rbq2) {
        if (rbq2 != null) {
            this.ckwy.add(rbq2);
        }
    }

    public boolean wct() {
        if (this.ckwy.isEmpty()) {
            return false;
        }
        this.ckwy.remove(this.ckwy.size() - 1);
        return true;
    }

    public void clear() {
        this.ckwy.clear();
    }

    public int size() {
        return this.ckwy.size();
    }

    public rbq eru(int n) {
        return (rbq)this.ckwy.get(n);
    }

    public void setDuration(float f) {
        this.Duration = Float.isNaN(f) || f < 0.1f ? 0.1f : f;
    }

    public float getDuration() {
        return this.Duration;
    }

    public void aaa(SFCameraKeyframePath$Easing sFCameraKeyframePath$Easing) {
        if (sFCameraKeyframePath$Easing != null) {
            this.ckwz = sFCameraKeyframePath$Easing;
        }
    }

    public SFCameraKeyframePath$Easing wcu() {
        return this.ckwz;
    }

    public void axr(boolean bl) {
        this.aits = bl;
    }

    public boolean lhl() {
        return this.aits;
    }

    public float wcv() {
        if (this.ckwy.isEmpty()) {
            return 0.0f;
        }
        float f = this.ckwy.size() >= 2 ? this.Duration : 0.0f;
        for (rbq rbq2 : this.ckwy) {
            f += rbq2.ckwv;
        }
        return f;
    }

    public boolean aaa(float f, SFVector3 sFVector3, nir nir2, float[] fArray) {
        float f2;
        int n = this.ckwy.size();
        if (n == 0) {
            return false;
        }
        if (n == 1) {
            this.aaa((rbq)this.ckwy.get(0), sFVector3, nir2, fArray);
            return true;
        }
        if (Float.isNaN(f) || f < 0.0f) {
            f = 0.0f;
        }
        if (f > (f2 = this.wcv())) {
            f = f2;
        }
        float[] fArray2 = new float[n - 1];
        float f3 = 0.0f;
        for (int i = 0; i < n - 1; ++i) {
            fArray2[i] = SFVector3.distance(((rbq)this.ckwy.get((int)i)).ckws, ((rbq)this.ckwy.get((int)(i + 1))).ckws);
            f3 += fArray2[i];
        }
        float f4 = 0.0f;
        for (int i = 0; i < n; ++i) {
            float f5;
            rbq rbq2 = (rbq)this.ckwy.get(i);
            if (f <= f4 + rbq2.ckwv || i == n - 1) {
                this.aaa(rbq2, sFVector3, nir2, fArray);
                return true;
            }
            f4 += rbq2.ckwv;
            float f6 = f5 = f3 > 0.0f ? this.Duration * (fArray2[i] / f3) : this.Duration / (float)(n - 1);
            if (f <= f4 + f5 || i == n - 2) {
                float f7;
                float f8 = f7 = f5 > 0.0f ? (f - f4) / f5 : 1.0f;
                if (f7 < 0.0f) {
                    f7 = 0.0f;
                }
                if (f7 > 1.0f) {
                    f7 = 1.0f;
                }
                if (this.ckwz == SFCameraKeyframePath$Easing.SMOOTH) {
                    f7 = f7 * f7 * (3.0f - 2.0f * f7);
                }
                this.aaa(i, f7, sFVector3, nir2, fArray);
                return true;
            }
            f4 += f5;
        }
        this.aaa((rbq)this.ckwy.get(n - 1), sFVector3, nir2, fArray);
        return true;
    }

    private void aaa(rbq rbq2, SFVector3 sFVector3, nir nir2, float[] fArray) {
        sFVector3.set(rbq2.ckws);
        nir2.acm(rbq2.ckwt);
        fArray[0] = rbq2.ckwu;
    }

    private void aaa(int n, float f, SFVector3 sFVector3, nir nir2, float[] fArray) {
        int n2 = this.ckwy.size();
        SFVector3 sFVector32 = ((rbq)this.ckwy.get((int)Math.max((int)(n - 1), (int)0))).ckws;
        SFVector3 sFVector33 = ((rbq)this.ckwy.get((int)n)).ckws;
        SFVector3 sFVector34 = ((rbq)this.ckwy.get((int)(n + 1))).ckws;
        SFVector3 sFVector35 = ((rbq)this.ckwy.get((int)Math.min((int)(n + 2), (int)(n2 - 1)))).ckws;
        SFCameraKeyframePath.aaa(sFVector32, sFVector33, sFVector34, sFVector35, f, sFVector3);
        nir nir3 = ((rbq)this.ckwy.get((int)n)).ckwt;
        nir nir4 = new nir(((rbq)this.ckwy.get((int)(n + 1))).ckwt);
        if (nir3.acp(nir4) < 0.0f) {
            nir4.multiply(-1.0f);
        }
        if (f <= 0.0f) {
            nir2.acm(nir3);
        } else if (f >= 1.0f) {
            nir2.acm(nir4);
        } else {
            nir2.aac(nir3, nir4, f);
        }
        nir2.normalize();
        fArray[0] = ((rbq)this.ckwy.get((int)n)).ckwu + (((rbq)this.ckwy.get((int)(n + 1))).ckwu - ((rbq)this.ckwy.get((int)n)).ckwu) * f;
    }

    static void aaa(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33, SFVector3 sFVector34, float f, SFVector3 sFVector35) {
        if (SFVector3.distance(sFVector32, sFVector33) < 1.0E-6f) {
            sFVector35.set(sFVector32);
            return;
        }
        SFVector3 sFVector36 = sFVector3;
        SFVector3 sFVector37 = sFVector34;
        if (SFVector3.distance(sFVector3, sFVector32) < 1.0E-6f) {
            sFVector36 = new SFVector3(2.0f * sFVector32.x - sFVector33.x, 2.0f * sFVector32.y - sFVector33.y, 2.0f * sFVector32.z - sFVector33.z);
        }
        if (SFVector3.distance(sFVector33, sFVector34) < 1.0E-6f) {
            sFVector37 = new SFVector3(2.0f * sFVector33.x - sFVector32.x, 2.0f * sFVector33.y - sFVector32.y, 2.0f * sFVector33.z - sFVector32.z);
        }
        float f2 = 0.0f;
        float f3 = f2 + SFCameraKeyframePath.aax(sFVector36, sFVector32);
        float f4 = f3 + SFCameraKeyframePath.aax(sFVector32, sFVector33);
        float f5 = f4 + SFCameraKeyframePath.aax(sFVector33, sFVector37);
        float f6 = f3 + (f4 - f3) * f;
        SFVector3 sFVector38 = SFCameraKeyframePath.aaa(sFVector36, sFVector32, f2, f3, f6);
        SFVector3 sFVector39 = SFCameraKeyframePath.aaa(sFVector32, sFVector33, f3, f4, f6);
        SFVector3 sFVector310 = SFCameraKeyframePath.aaa(sFVector33, sFVector37, f4, f5, f6);
        SFVector3 sFVector311 = SFCameraKeyframePath.aaa(sFVector38, sFVector39, f2, f4, f6);
        SFVector3 sFVector312 = SFCameraKeyframePath.aaa(sFVector39, sFVector310, f3, f5, f6);
        SFVector3 sFVector313 = SFCameraKeyframePath.aaa(sFVector311, sFVector312, f3, f4, f6);
        sFVector35.set(sFVector313);
    }

    private static float aax(SFVector3 sFVector3, SFVector3 sFVector32) {
        return (float)Math.sqrt(SFVector3.distance(sFVector3, sFVector32));
    }

    private static SFVector3 aaa(SFVector3 sFVector3, SFVector3 sFVector32, float f, float f2, float f3) {
        float f4 = f2 - f;
        if (f4 < 1.0E-6f) {
            return new SFVector3(sFVector3);
        }
        float f5 = (f2 - f3) / f4;
        float f6 = (f3 - f) / f4;
        return new SFVector3(sFVector3.x * f5 + sFVector32.x * f6, sFVector3.y * f5 + sFVector32.y * f6, sFVector3.z * f5 + sFVector32.z * f6);
    }
}

