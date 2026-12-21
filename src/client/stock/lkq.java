// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class lkq {
    private boolean Initialized = false;
    private int Value = 0;
    private int bcmq = 0;
    final /* synthetic */ lkp bcmr;

    lkq(lkp lkp2) {
        this.bcmr = lkp2;
    }

    public void djz(int n) {
        if (!this.Initialized) {
            this.Initialized = true;
            this.Value = n;
            this.bcmq = n;
            return;
        }
        this.Value = n;
    }

    public float qfg() {
        int n = this.Value - this.bcmq;
        this.bcmq = this.Value;
        return (float)n / (float)this.bcmr.bcmo;
    }
}

