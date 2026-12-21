// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nso {
    private float bvmr = 0.0f;
    private float bvms = 0.0f;
    private float bvmt = 0.0f;
    private float bvmu = 40.0f;
    private float bvmv = 0.7853982f;
    private float bvmw = 0.8f;
    private float bvmx = 1.5f;
    private float bvmy = 1.5f;
    private float bvnb = 0.0f;
    private float bvnc = 0.0f;
    private float bvnd = 0.0f;
    private float bvne = 40.0f;
    private float bvnf = 0.7853982f;
    private float bvng = 0.8f;
    private float bvnh = 1.5f;
    private float bvni = 1.5f;
    public static final float cyod = 0.01f;
    private boolean csqc = false;
    private float cyoe = 0.0f;
    private float cyof = 0.0f;
    private boolean cyog = false;

    public void azn(float f) {
        if (f <= 0.0f) {
            return;
        }
        if (this.csqc) {
            float[] fArray = nso.aaa(this.bvms, this.bvmr, this.cyoe, this.bvmv, this.bvmw, this.bvmx, this.bvmy, f);
            this.bvms = fArray[0];
            this.bvmr = fArray[1];
            float[] fArray2 = nso.aaa(this.bvnc, this.bvnb, this.cyof, this.bvnf, this.bvng, this.bvnh, this.bvni, f);
            this.bvnc = fArray2[0];
            this.bvnb = fArray2[1];
            this.cyog = nso.acz(this.cyoe, this.bvmv) || nso.acz(this.cyof, this.bvnf);
            this.bvmt = 0.0f;
            this.bvnd = 0.0f;
            return;
        }
        this.azl(f);
        this.bvmt = 0.0f;
        this.azm(f);
        this.bvnd = 0.0f;
    }

    public void ayz(float f) {
        this.bvmt += f;
    }

    public void acy(float f, float f2) {
        this.csqc = true;
        this.cyoe = f;
        this.cyof = f2;
    }

    public void yss() {
        this.csqc = false;
        this.cyog = false;
        this.bvmr = 0.0f;
        this.bvnb = 0.0f;
    }

    public boolean xzp() {
        return this.csqc;
    }

    public boolean yst() {
        return this.cyog;
    }

    public void aza(float f) {
        this.bvnd += f;
    }

    public float svf() {
        return this.bvms;
    }

    public float svg() {
        return this.bvnc;
    }

    public void azb(float f) {
        this.bvmu = f;
    }

    public float svh() {
        return this.bvmu;
    }

    public void azc(float f) {
        this.bvmw = f;
    }

    public float svi() {
        return this.bvmw;
    }

    public void azd(float f) {
        this.bvmv = f;
    }

    public float svj() {
        return this.bvmv;
    }

    public void aze(float f) {
        this.bvmx = f;
    }

    public float svk() {
        return this.bvmx;
    }

    public void azf(float f) {
        this.bvmy = f;
    }

    public float svl() {
        return this.bvmy;
    }

    public void azg(float f) {
        this.bvne = f;
    }

    public float svm() {
        return this.bvne;
    }

    public void azh(float f) {
        this.bvng = f;
    }

    public float svn() {
        return this.bvng;
    }

    public void azi(float f) {
        this.bvnf = f;
    }

    public float svo() {
        return this.bvnf;
    }

    public void azj(float f) {
        this.bvnh = f;
    }

    public float svp() {
        return this.bvnh;
    }

    public void azk(float f) {
        this.bvni = f;
    }

    public float svq() {
        return this.bvni;
    }

    private static boolean acz(float f, float f2) {
        return nhd.axy(f) > f2 + 0.01f;
    }

    private static float[] aaa(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        if (f4 == 0.0f) {
            return new float[]{0.0f, 0.0f};
        }
        float f9 = nhd.aax(f3, -f4, f4);
        float f10 = f9 - f;
        float f11 = f5 / nhd.abu(0.05f, f6);
        float f12 = f5 / nhd.abu(0.05f, f7);
        float f13 = nhd.abt(f5, (float)Math.sqrt(2.0f * f12 * nhd.axy(f10)));
        float f14 = nhd.axx(f10) * f13;
        float f15 = f2 < f14 ? nhd.abt(f14, f2 + (f2 < 0.0f ? f12 : f11) * f8) : nhd.abu(f14, f2 - (f2 > 0.0f ? f12 : f11) * f8);
        if (f15 * f10 > 0.0f && nhd.axy(f15) > f13) {
            f15 = f14;
        }
        float f16 = f15 * f8;
        if (nhd.axy(f10) < 1.0E-6f || f16 * f10 > 0.0f && nhd.axy(f16) >= nhd.axy(f10)) {
            return new float[]{f9, 0.0f};
        }
        return new float[]{nhd.aax(f + f16, -f4, f4), f15};
    }

    private void azl(float f) {
        float f2;
        assert (f > 0.0f);
        if (this.bvmv == 0.0f) {
            this.bvms = 0.0f;
            this.bvmr = 0.0f;
            return;
        }
        if (this.bvmt != 0.0f) {
            f2 = nhd.axx(this.bvmt);
            this.bvmr += f2 * this.bvmw / this.bvmx * f;
        } else {
            f2 = nhd.axy(this.bvmr);
            this.bvmr -= nhd.axx(this.bvmr) * nhd.abt(f2, this.bvmw / this.bvmy * f);
        }
        this.bvmr = nhd.aax(this.bvmr, -this.bvmw, this.bvmw);
        this.bvms += f * this.bvmr;
        f2 = nhd.aax(this.bvms, -this.bvmv, this.bvmv);
        if (f2 != this.bvms) {
            this.bvmr = 0.0f;
        }
        this.bvms = f2;
    }

    private void azm(float f) {
        float f2;
        assert (f > 0.0f);
        if (this.bvnf == 0.0f) {
            this.bvnc = 0.0f;
            this.bvnb = 0.0f;
            return;
        }
        if (this.bvnd != 0.0f) {
            f2 = nhd.axx(this.bvnd);
            this.bvnb += f2 * this.bvng / this.bvnh * f;
        } else {
            f2 = nhd.axy(this.bvnb);
            this.bvnb -= nhd.axx(this.bvnb) * nhd.abt(f2, this.bvng / this.bvni * f);
        }
        this.bvnb = nhd.aax(this.bvnb, -this.bvng, this.bvng);
        this.bvnc += f * this.bvnb;
        f2 = nhd.aax(this.bvnc, -this.bvnf, this.bvnf);
        if (f2 != this.bvnc) {
            this.bvnb = 0.0f;
        }
        this.bvnc = f2;
    }
}

