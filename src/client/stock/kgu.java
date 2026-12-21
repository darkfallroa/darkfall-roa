// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kgu
implements ndk {
    final /* synthetic */ kgt aydn;

    kgu(kgt kgt2) {
        this.aydn = kgt2;
    }

    @Override
    public void observeEvent() {
        if (this.aydn.ayce <= 0 || this.aydn.aydg == null) {
            return;
        }
        this.aydn.aydg.aan(this.aydn.ayce, this.aydn.aycc, this.aydn.aycd);
    }
}

