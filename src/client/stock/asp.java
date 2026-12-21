// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class asp
extends asq {
    public nip gls = null;

    public asp() {
        super(28);
    }

    public asp(nip nip2) {
        super(28);
        this.gls = nip2;
    }

    @Override
    public Object bzj() {
        return this.gls;
    }

    @Override
    protected void aab(asq asq2) {
        super.aab(asq2);
        asp asp2 = (asp)asq2;
        if (this.gls != null) {
            asp2.gls = this.gls;
        }
    }
}

