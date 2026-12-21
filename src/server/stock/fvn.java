// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class fvn
extends l {
    public SFVector3[] eyf = null;
    public float[] eyg = null;

    @Override
    public void a(doy doy2) {
        this.eyf = doy2.eyf;
        this.eyg = doy2.eyg;
    }

    @Override
    public Object clone() {
        fvn fvn2 = (fvn)super.clone();
        return fvn2;
    }
}

