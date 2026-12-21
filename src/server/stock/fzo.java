// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fzo
extends dzl {
    public int adw;
    public int adx;
    public dbu hbj = new dbu();
    public dbu hbk = new dbu();
    public dbu hbl = new dbu();
    public dbu hbm = new dbu();

    @Override
    public Object clone() {
        fzo fzo2 = (fzo)super.clone();
        fzo2.hbj = (dbu)this.hbj.clone();
        fzo2.hbk = (dbu)this.hbk.clone();
        fzo2.hbl = (dbu)this.hbl.clone();
        fzo2.hbm = (dbu)this.hbm.clone();
        return fzo2;
    }

    public void b(bgx bgx2) {
        this.adw = 0;
        this.adw += bgx2.crM;
        this.adw += bgx2.crQ;
        this.adw += bgx2.crU;
        this.adw += bgx2.crY;
        this.adw += bgx2.crO;
        this.adw += bgx2.crS;
        this.adw += bgx2.crW;
        this.adw += bgx2.csa;
        this.adx = 0;
        this.adx += bgx2.crN;
        this.adx += bgx2.crR;
        this.adx += bgx2.crV;
        this.adx += bgx2.crZ;
        this.adx += bgx2.crP;
        this.adx += bgx2.crT;
        this.adx += bgx2.crX;
        this.adx += bgx2.csb;
        this.hbj.ni(bgx2.crN);
        this.hbj.nk(bgx2.crP);
        this.hbj.nh(bgx2.crM);
        this.hbj.nj(bgx2.crO);
        this.hbk.ni(bgx2.crR);
        this.hbk.nk(bgx2.crT);
        this.hbk.nh(bgx2.crQ);
        this.hbk.nj(bgx2.crS);
        this.hbl.ni(bgx2.crV);
        this.hbl.nk(bgx2.crX);
        this.hbl.nh(bgx2.crU);
        this.hbl.nj(bgx2.crW);
        this.hbm.ni(bgx2.crZ);
        this.hbm.nk(bgx2.csb);
        this.hbm.nh(bgx2.crY);
        this.hbm.nj(bgx2.csa);
    }
}

