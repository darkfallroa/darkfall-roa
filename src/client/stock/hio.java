// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hio
implements ndk {
    public int akyg;
    static final /* synthetic */ boolean alfb;
    final /* synthetic */ him alfc;

    hio(him him2, int n) {
        this.alfc = him2;
        this.akyg = n;
        if (!alfb && this.akyg == 0) {
            throw new AssertionError();
        }
    }

    @Override
    public final void observeEvent() {
        etk etk2 = (etk)((hib)this.alfc.axfv).bcbv.bcar.btqa.atl(14341);
        etk2.cjw(this.akyg);
        etk2.aab(null);
        etk2.bfa(net.bpgp);
        ((hib)this.alfc.axfv).bcbv.bcar.btqb.aah(etk2);
    }

    static {
        alfb = !him.class.desiredAssertionStatus();
    }
}

