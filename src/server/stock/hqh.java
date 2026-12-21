// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hqh
extends dzl {
    public int crD;
    public int crE;
    public int crF;
    public lqu iuL = new lqu();

    @Override
    public Object clone() {
        hqh hqh2 = (hqh)super.clone();
        hqh2.iuL = (lqu)this.iuL.clone();
        return hqh2;
    }

    public void b(bgx bgx2) {
        this.Af(bgx2.crD);
        this.Ag(bgx2.crE);
        this.Ah(bgx2.crF);
    }

    public void Af(int n2) {
        this.crD = n2;
        this.iuL.LG(n2);
    }

    public void Ag(int n2) {
        this.crE = n2;
        this.iuL.LH(n2);
    }

    public void Ah(int n2) {
        this.crF = n2;
        this.iuL.LI(n2);
    }
}

