// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hja
implements ndk {
    public int akyg;
    static final /* synthetic */ boolean algj;
    final /* synthetic */ hiz algk;

    hja(hiz hiz2, int n) {
        this.algk = hiz2;
        this.akyg = n;
        if (!algj && this.akyg == 0) {
            throw new AssertionError();
        }
    }

    @Override
    public final void observeEvent() {
        etk etk2 = (etk)((hib)this.algk.axfv).bcbv.bcar.btqa.atl(14341);
        etk2.cjw(this.akyg);
        etk2.aab(null);
        etk2.bfa(net.bpgp);
        ((hib)this.algk.axfv).bcbv.bcar.btqb.aah(etk2);
        this.algk.bam(false);
    }

    static {
        algj = !hiz.class.desiredAssertionStatus();
    }
}

