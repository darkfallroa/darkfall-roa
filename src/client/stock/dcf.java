// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dcf
extends dcj {
    public String[] tlp = new String[1];
    public int[] tlq = new int[1];

    @Override
    public void aab(mta mta2) {
        this.tlp = mta2.tlp;
        this.tlq = mta2.tlq;
    }

    @Override
    public Object clone() {
        dcf dcf2 = (dcf)super.clone();
        dcf2.tlp = (String[])this.tlp.clone();
        dcf2.tlq = (int[])this.tlq.clone();
        return dcf2;
    }
}

