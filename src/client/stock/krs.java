// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class krs
implements nds {
    final /* synthetic */ boolean azvk;
    final /* synthetic */ int azvl;
    final /* synthetic */ boolean azvm;
    final /* synthetic */ krm azvn;

    krs(krm krm2, boolean bl, int n, boolean bl2) {
        this.azvn = krm2;
        this.azvk = bl;
        this.azvl = n;
        this.azvm = bl2;
    }

    @Override
    public void cwl(int n) {
        if (this.azvk) {
            if (this.azvn.azuh != null && !this.azvn.azuh.okr()) {
                if (this.azvn.azuh.okv() == null) {
                    this.azvn.azuh.okw();
                }
                this.azvn.azuh.aat(this.azvl, 1, 0);
            }
        } else if (this.azvm) {
            this.azvn.dgs(this.azvl);
        }
    }
}

