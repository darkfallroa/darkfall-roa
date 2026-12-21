// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class dcg
extends dcj {
    public SFVector3[] tlr = null;
    public float[] tls = null;

    @Override
    public void aab(mta mta2) {
        this.tlr = mta2.tlr;
        this.tls = mta2.tls;
    }

    @Override
    public Object clone() {
        dcg dcg2 = (dcg)super.clone();
        return dcg2;
    }
}

