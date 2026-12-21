// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dci
extends dcj {
    public String[] tlz = null;
    public int[] tma = null;
    public int[] tmb = null;

    @Override
    public void aab(mta mta2) {
        this.tlz = mta2.tlz;
        this.tma = mta2.tma;
        this.tmb = mta2.tmb;
    }

    @Override
    public Object clone() {
        dci dci2 = (dci)super.clone();
        return dci2;
    }
}

