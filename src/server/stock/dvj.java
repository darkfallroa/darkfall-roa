// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dvj
extends dbn {
    private float aaF = 0.0f;
    private float eHJ = 0.0f;
    private float fI = 0.0f;
    private float fJ = 0.0f;
    private float fK = 0.0f;

    public float atr() {
        return this.aaF;
    }

    public void aw(float f2) {
        this.aaF = f2;
    }

    public float awl() {
        return this.eHJ;
    }

    public void fl(float f2) {
        this.eHJ = f2;
    }

    public float cb() {
        return this.fI;
    }

    public void u(float f2) {
        this.fI = f2;
    }

    public float cc() {
        return this.fJ;
    }

    public void v(float f2) {
        this.fJ = f2;
    }

    public float cd() {
        return this.fK;
    }

    public void w(float f2) {
        this.fK = f2;
    }

    @Override
    public float D(int n2) {
        switch (n2) {
            case 5: {
                return this.aaF;
            }
            case 6: {
                return this.eHJ;
            }
            case 20: {
                return this.fI;
            }
            case 19: {
                return this.fJ;
            }
            case 21: {
                return this.fK;
            }
        }
        return super.D(n2);
    }

    @Override
    protected void a(kor kor2) {
        super.a(kor2);
        dvj dvj2 = (dvj)kor2;
        dvj2.aw(this.aaF);
        dvj2.fl(this.eHJ);
        dvj2.u(this.fI);
        dvj2.v(this.fJ);
        dvj2.w(this.fK);
    }
}

