// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ski
implements ndk {
    final /* synthetic */ int cwmm;
    final /* synthetic */ skf cwmn;

    ski(skf skf2, int n) {
        this.cwmn = skf2;
        this.cwmm = n;
    }

    @Override
    public void observeEvent() {
        if (this.cwmn.cwlk.ypg() == this.cwmm) {
            return;
        }
        this.cwmn.cwlk.frf(this.cwmm);
        this.cwmn.ype();
    }
}

