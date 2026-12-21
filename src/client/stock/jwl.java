// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jwl {
    public final float awbm;
    public final ndc awbn;

    public jwl(float f, ndc ndc2) {
        this.awbm = f;
        this.awbn = ndc2;
    }

    float osf() {
        return (float)(this.awbn.pbg() * ((nkh)this.awbn.ajm((int)0, (int)0)).btxx.W) * this.awbm;
    }
}

