// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class eng
extends l {
    public String[] eyk = null;
    public int[] eyl = null;
    public int[] eym = null;

    @Override
    public void a(doy doy2) {
        this.eyk = doy2.eyk;
        this.eyl = doy2.eyl;
        this.eym = doy2.eym;
    }

    @Override
    public Object clone() {
        eng eng2 = (eng)super.clone();
        return eng2;
    }
}

