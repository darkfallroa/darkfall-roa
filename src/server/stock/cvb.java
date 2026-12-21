// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cvb
extends evf {
    private float aaD = 0.0f;
    private float eaB = 0.0f;
    private float eaC = 0.0f;

    public float Zs() {
        return this.aaD;
    }

    public void au(float f2) {
        this.aaD = f2;
    }

    public float ajO() {
        return this.eaB;
    }

    public void dS(float f2) {
        this.eaB = f2;
    }

    public float ajP() {
        return this.eaC;
    }

    public void dT(float f2) {
        this.eaC = f2;
    }

    @Override
    public float D(int n2) {
        switch (n2) {
            case 2: {
                return this.aaD;
            }
            case 23: {
                return this.eaB;
            }
            case 13: {
                return this.eaC;
            }
        }
        return super.D(n2);
    }

    @Override
    protected void a(kor kor2) {
        super.a(kor2);
        cvb cvb2 = (cvb)kor2;
        cvb2.au(this.aaD);
        cvb2.dS(this.eaB);
        cvb2.dT(this.eaC);
    }
}

