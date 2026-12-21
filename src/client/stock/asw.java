// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class asw
extends asq {
    public SFVector3 czi = null;

    public asw() {
        super(39);
    }

    @Override
    public Object bzj() {
        return new SFVector3(this.czi);
    }

    @Override
    protected void aab(asq asq2) {
        super.aab(asq2);
        asw asw2 = (asw)asq2;
        asw2.czi = new SFVector3(this.czi);
    }
}

