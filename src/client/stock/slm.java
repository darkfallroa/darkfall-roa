// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class slm
implements ndk {
    final /* synthetic */ int cwwo;
    final /* synthetic */ sla cwwp;

    slm(sla sla2, int n) {
        this.cwwp = sla2;
        this.cwwo = n;
    }

    @Override
    public void observeEvent() {
        if (this.cwwp.cwus[this.cwwo] == 0 || !this.cwwp.cwuv[this.cwwo]) {
            return;
        }
        this.cwwp.frm(this.cwwp.cwus[this.cwwo]);
    }
}

