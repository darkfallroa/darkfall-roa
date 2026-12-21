// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hcw {
    private float cC = 0.0f;
    private float cD = 0.0f;
    private float cE = 0.0f;
    private float cF = 40.0f;
    private float cG = 0.7853982f;
    private float cH = 0.8f;
    private float cI = 1.5f;
    private float cJ = 1.5f;
    private float hTR = 10.0f;
    private float hTS = 1.0f;
    private float cK = 0.0f;
    private float cL = 0.0f;
    private float cM = 0.0f;
    private float cN = 40.0f;
    private float cO = 0.7853982f;
    private float cP = 0.8f;
    private float cQ = 1.5f;
    private float cR = 1.5f;
    private float hTT = 10.0f;
    private float hTU = 1.0f;

    public void r(float f2, float f3) {
        if (f3 <= 0.0f) {
            return;
        }
        this.n(f3);
        this.cE = 0.0f;
        this.o(f3);
        this.cM = 0.0f;
    }

    public void b(float f2) {
        this.cE += f2;
    }

    public void c(float f2) {
        this.cM += f2;
    }

    public float aB() {
        return this.cD;
    }

    public float aC() {
        return this.cL;
    }

    public void d(float f2) {
        this.cF = f2;
    }

    public float aD() {
        return this.cF;
    }

    public void e(float f2) {
        this.cH = f2;
    }

    public float aE() {
        return this.cH;
    }

    public void f(float f2) {
        this.cG = f2;
    }

    public float aF() {
        return this.cG;
    }

    public void g(float f2) {
        this.cI = f2;
    }

    public float aG() {
        return this.cI;
    }

    public void h(float f2) {
        this.cJ = f2;
    }

    public float aH() {
        return this.cJ;
    }

    public void i(float f2) {
        this.cN = f2;
    }

    public float aI() {
        return this.cN;
    }

    public void j(float f2) {
        this.cP = f2;
    }

    public float aJ() {
        return this.cP;
    }

    public void k(float f2) {
        this.cG = f2;
    }

    public float aK() {
        return this.cO;
    }

    public void l(float f2) {
        this.cQ = f2;
    }

    public float aL() {
        return this.cQ;
    }

    public void m(float f2) {
        this.cR = f2;
    }

    public float aM() {
        return this.cR;
    }

    private void n(float f2) {
        assert (f2 > 0.0f);
        if (this.cE != 0.0f) {
            float f3 = izc.r(this.cF * this.cE, -1.0f, 1.0f);
            this.cC += f3 * this.cH / this.cI * f2;
        } else {
            float f4 = izc.abs(this.cC);
            this.cC -= izc.ix(this.cC) * izc.min(f4, this.cH / this.cJ * f2);
        }
        this.cC = izc.r(this.cC, -this.cH, this.cH);
        this.cD += f2 * this.cC;
        this.cD = izc.r(this.cD, -this.cG, this.cG);
    }

    private void o(float f2) {
        assert (f2 > 0.0f);
        if (this.cM != 0.0f) {
            float f3 = izc.r(this.cN * this.cM, -1.0f, 1.0f);
            this.cK += f3 * this.cP / this.cQ * f2;
        } else {
            float f4 = izc.abs(this.cK);
            this.cK -= izc.ix(this.cK) * izc.min(f4, this.cP / this.cR * f2);
        }
        this.cK = izc.r(this.cK, -this.cP, this.cP);
        this.cL += f2 * this.cK;
        this.cL = izc.r(this.cL, -this.cO, this.cO);
    }
}

