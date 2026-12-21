// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class csn
extends csl {
    public afu rcc;
    public float orj;
    final /* synthetic */ csk ckha;

    public csn(csk csk2) {
        this.ckha = csk2;
        super(csk2);
        this.rcc = null;
        this.orj = 0.0f;
    }

    public float fsh() {
        if (this.rcc.getType() == 464 && this.ckha.rbs instanceof cux) {
            return this.orj;
        }
        if (this.orj > 0.0f) {
            return this.orj;
        }
        return this.rcc.aom();
    }
}

