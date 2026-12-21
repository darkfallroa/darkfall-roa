// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dco
extends dca {
    public int tmw;
    public int tmx;
    public int tmy;
    public dcp tmz = new dcp();

    @Override
    public Object clone() {
        dco dco2 = (dco)super.clone();
        dco2.tmz = (dcp)this.tmz.clone();
        return dco2;
    }

    public void aab(mfo mfo2) {
        this.bov(mfo2.tmw);
        this.bow(mfo2.tmx);
        this.box(mfo2.tmy);
    }

    public void bov(int n) {
        this.tmw = n;
        this.tmz.boy(n);
    }

    public void bow(int n) {
        this.tmx = n;
        this.tmz.boz(n);
    }

    public void box(int n) {
        this.tmy = n;
        this.tmz.bpa(n);
    }
}

