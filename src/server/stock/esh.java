// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class esh
extends l {
    public String[] eyh = null;
    public int[] eyi = null;
    public int[] eyj = null;

    @Override
    public void a(doy doy2) {
        this.eyh = doy2.eyh;
        this.eyi = doy2.eyi;
        this.eyj = doy2.eyj;
    }

    @Override
    public Object clone() {
        esh esh2 = (esh)super.clone();
        return esh2;
    }
}

