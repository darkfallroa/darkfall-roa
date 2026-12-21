// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dck
extends dcj {
    public String[] tmc = null;
    public int[] tmd = null;
    public int[] tme = null;

    @Override
    public void aab(mta mta2) {
        this.tmc = mta2.tmc;
        this.tmd = mta2.tmd;
        this.tme = mta2.tme;
    }

    @Override
    public Object clone() {
        dck dck2 = (dck)super.clone();
        return dck2;
    }
}

