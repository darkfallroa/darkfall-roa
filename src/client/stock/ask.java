// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ask
extends asq {
    public float cxp = 0.0f;

    public ask() {
        super(18);
    }

    @Override
    public Object bzj() {
        return Float.valueOf(this.cxp);
    }

    @Override
    protected void aab(asq asq2) {
        super.aab(asq2);
        ask ask2 = (ask)asq2;
        ask2.cxp = this.cxp;
    }
}

