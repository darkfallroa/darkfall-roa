// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class sdz
implements ndk {
    final /* synthetic */ izz cuxb;

    sdz(izz izz2) {
        this.cuxb = izz2;
    }

    @Override
    public final void observeEvent() {
        if (!this.cuxb.Initialized || this.cuxb.cstn == null || this.cuxb.cstn.isEmpty()) {
            this.cuxb.csto = false;
            return;
        }
        double d = this.cuxb.axfv.axkj.ryj();
        if (d - this.cuxb.cuwy >= 0.06666666666666667) {
            this.cuxb.cuwy = d;
            this.cuxb.psm();
        }
        this.cuxb.axfv.axkj.aag(this.cuxb.cuxa);
    }
}

