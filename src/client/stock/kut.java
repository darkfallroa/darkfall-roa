// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kut
implements ndk {
    static final /* synthetic */ boolean bahl;
    final /* synthetic */ kup bahm;

    kut(kup kup2) {
        this.bahm = kup2;
    }

    @Override
    public final void observeEvent() {
        if (!bahl && !this.bahm.Initialized) {
            throw new AssertionError();
        }
        this.bahm.bahc = !this.bahm.bahc;
        this.bahm.bags.bgn(this.bahm.bahc);
        for (int i = 0; i < this.bahm.bagl.length; ++i) {
            if (this.bahm.bagl[i].bahs) {
                this.bahm.bagm[i].bga(this.bahm.bahc);
                continue;
            }
            if (!this.bahm.bagl[i].clsa) continue;
            this.bahm.bagm[i].bga(!this.bahm.bahc);
        }
    }

    static {
        bahl = !kup.class.desiredAssertionStatus();
    }
}

