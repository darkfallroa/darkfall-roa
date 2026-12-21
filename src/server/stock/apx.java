// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class apx
extends dzl {
    public int adI;
    public int adJ;
    public int adK;
    public int adL;
    public int adM;
    public nh aOp = new nh();

    @Override
    public Object clone() {
        apx apx2 = (apx)super.clone();
        apx2.aOp = (nh)this.aOp.clone();
        return apx2;
    }

    public void a(abp abp2) {
        this.eK(abp2.adI);
        this.eL(abp2.adJ);
        this.eM(abp2.adK);
        this.eN(abp2.adL);
        this.eO(abp2.adM);
    }

    public void eK(int n2) {
        this.adI = n2;
        if (this.adI > this.aOp.GV) {
            this.aOp.GV = this.adI;
        }
    }

    public void eL(int n2) {
        this.adJ = n2;
        if (this.adJ > this.aOp.GW) {
            this.aOp.GW = this.adJ;
        }
    }

    public void eM(int n2) {
        this.adK = n2;
        if (this.adK > this.aOp.GX) {
            this.aOp.GX = this.adK;
        }
    }

    public void eN(int n2) {
        this.adL = n2;
        if (this.adL > this.aOp.GY) {
            this.aOp.GY = this.adL;
        }
    }

    public void eO(int n2) {
        this.adM = n2;
        if (this.adM > this.aOp.GZ) {
            this.aOp.GZ = this.adM;
        }
    }
}

