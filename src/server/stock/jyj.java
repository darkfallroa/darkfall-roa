// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class jyj
extends dzl {
    public int adF;
    public int adG;
    public int adH;
    public bto jVF = new bto();

    @Override
    public Object clone() {
        jyj jyj2 = (jyj)super.clone();
        jyj2.jVF = (bto)this.jVF.clone();
        return jyj2;
    }

    public void a(abp abp2) {
        this.Gc(abp2.adF);
        this.Gd(abp2.adG);
        this.Ge(abp2.adH);
    }

    public void Gc(int n2) {
        this.adF = n2;
        this.jVF.jh(n2);
    }

    public void Gd(int n2) {
        this.adG = n2;
        this.jVF.ji(n2);
    }

    public void Ge(int n2) {
        this.adH = n2;
        this.jVF.jj(n2);
    }
}

