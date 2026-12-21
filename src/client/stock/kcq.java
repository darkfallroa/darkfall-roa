// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kcq
implements ndk {
    final /* synthetic */ kco axpu;

    kcq(kco kco2) {
        this.axpu = kco2;
    }

    @Override
    public final void observeEvent() {
        if (this.axpu.axpr.axfv.pad() || this.axpu.axpr.axfv.pae()) {
            this.axpu.pby();
        } else {
            this.axpu.pbz();
        }
    }
}

