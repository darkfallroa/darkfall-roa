// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hjc
implements ndk {
    public int akyg;
    static final /* synthetic */ boolean algo;
    final /* synthetic */ hjb algp;

    hjc(hjb hjb2, int n) {
        this.algp = hjb2;
        this.akyg = n;
        if (!algo && this.akyg == 0) {
            throw new AssertionError();
        }
    }

    @Override
    public final void observeEvent() {
        if (this.algp.algl) {
            etk etk2 = (etk)((hib)this.algp.axfv).bcbv.bcar.btqa.atl(14341);
            etk2.cjw(this.akyg);
            etk2.aab(null);
            this.algp.bam(false);
            this.algp.algl = false;
            etk2.bfa(net.bpgp);
            ((hib)this.algp.axfv).bcbv.bcar.btqb.aah(etk2);
        }
    }

    static {
        algo = !hjb.class.desiredAssertionStatus();
    }
}

