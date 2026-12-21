// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nsn {
    private float bvmr = 0.0f;
    private float bvms = 0.0f;
    private float bvmt = 0.0f;
    private float bvmu = 40.0f;
    private float bvmv = 0.7853982f;
    private float bvmw = 0.8f;
    private float bvmx = 1.5f;
    private float bvmy = 1.5f;
    private float bvmz = 10.0f;
    private float bvna = 1.0f;
    private float bvnb = 0.0f;
    private float bvnc = 0.0f;
    private float bvnd = 0.0f;
    private float bvne = 40.0f;
    private float bvnf = 0.7853982f;
    private float bvng = 0.8f;
    private float bvnh = 1.5f;
    private float bvni = 1.5f;
    private float bvnj = 10.0f;
    private float bvnk = 1.0f;

    public void aby(float f, float f2) {
        if (f2 <= 0.0f) {
            return;
        }
        this.azl(f2);
        this.bvmt = 0.0f;
        this.azm(f2);
        this.bvnd = 0.0f;
    }

    public void ayz(float f) {
        this.bvmt += f;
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
        this.bvmv = f;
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

    private void azl(float f) {
        assert (f > 0.0f);
        if (this.bvmt != 0.0f) {
            float f2 = nhd.aax(this.bvmu * this.bvmt, -1.0f, 1.0f);
            this.bvmr += f2 * this.bvmw / this.bvmx * f;
        } else {
            float f3 = nhd.axy(this.bvmr);
            this.bvmr -= nhd.axx(this.bvmr) * nhd.abt(f3, this.bvmw / this.bvmy * f);
        }
        this.bvmr = nhd.aax(this.bvmr, -this.bvmw, this.bvmw);
        this.bvms += f * this.bvmr;
        this.bvms = nhd.aax(this.bvms, -this.bvmv, this.bvmv);
    }

    private void azm(float f) {
        assert (f > 0.0f);
        if (this.bvnd != 0.0f) {
            float f2 = nhd.aax(this.bvne * this.bvnd, -1.0f, 1.0f);
            this.bvnb += f2 * this.bvng / this.bvnh * f;
        } else {
            float f3 = nhd.axy(this.bvnb);
            this.bvnb -= nhd.axx(this.bvnb) * nhd.abt(f3, this.bvng / this.bvni * f);
        }
        this.bvnb = nhd.aax(this.bvnb, -this.bvng, this.bvng);
        this.bvnc += f * this.bvnb;
        this.bvnc = nhd.aax(this.bvnc, -this.bvnf, this.bvnf);
    }
}

