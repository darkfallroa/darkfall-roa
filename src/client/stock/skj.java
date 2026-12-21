// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class skj
implements ndk {
    final /* synthetic */ int cwmo;
    final /* synthetic */ skf cwmp;

    skj(skf skf2, int n) {
        this.cwmp = skf2;
        this.cwmo = n;
    }

    @Override
    public void observeEvent() {
        if (this.cwmp.cwlk.yph() == this.cwmo) {
            return;
        }
        this.cwmp.cwlk.frg(this.cwmo);
        this.cwmp.ype();
    }
}

