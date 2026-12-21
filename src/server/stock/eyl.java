// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class eyl
extends l {
    public String[] eyd = new String[1];
    public int[] eye = new int[1];

    @Override
    public void a(doy doy2) {
        this.eyd = doy2.eyd;
        this.eye = doy2.eye;
    }

    @Override
    public Object clone() {
        eyl eyl2 = (eyl)super.clone();
        eyl2.eyd = (String[])this.eyd.clone();
        eyl2.eye = (int[])this.eye.clone();
        return eyl2;
    }
}

