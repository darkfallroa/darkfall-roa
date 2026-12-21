// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class itx
extends dzl {
    public int crG;
    public int crH;
    public int crI;
    public int crJ;
    public int crK;
    public int crL;
    public eyc jho = new eyc();

    @Override
    public Object clone() {
        itx itx2 = (itx)super.clone();
        itx2.jho = (eyc)this.jho.clone();
        return itx2;
    }

    public void b(bgx bgx2) {
        this.DL(bgx2.crG);
        this.DM(bgx2.crH);
        this.DN(bgx2.crI);
        this.DO(bgx2.crJ);
        this.DP(bgx2.crK);
        this.DQ(bgx2.crL);
    }

    public void DL(int n2) {
        this.crG = n2;
        this.jho.rW(n2);
    }

    public void DM(int n2) {
        this.crH = n2;
        this.jho.rX(n2);
    }

    public void DN(int n2) {
        this.crI = n2;
        this.jho.rY(n2);
    }

    public void DO(int n2) {
        this.crJ = n2;
        this.jho.rZ(n2);
    }

    public void DP(int n2) {
        this.crK = n2;
        this.jho.sa(n2);
    }

    public void DQ(int n2) {
        this.crL = n2;
        this.jho.sb(n2);
    }
}

