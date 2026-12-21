// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hhs
implements ndk {
    public int akyg;
    private boolean akyh;
    final /* synthetic */ hhr akyi;

    hhs(hhr hhr2, int n, boolean bl) {
        this.akyi = hhr2;
        this.akyh = bl;
        this.akyg = n;
    }

    @Override
    public final void observeEvent() {
        if (this.akyi.akye != null) {
            this.akyi.akye.cwl(this.akyg);
        } else {
            if (this.akyh) {
                this.akyi.akyb.bga(true);
                this.akyi.akyc.bga(true);
            }
            etk etk2 = (etk)this.akyi.lwp().bcbv.bcar.btqa.atl(14341);
            etk2.cjw(this.akyg);
            etk2.bfa(net.bpgp);
            this.akyi.lwp().bcbv.bcar.btqb.aah(etk2);
        }
    }
}

