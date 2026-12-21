// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class izw
implements ndk {
    final /* synthetic */ izv asya;

    izw(izv izv2) {
        this.asya = izv2;
    }

    @Override
    public final void observeEvent() {
        if (this.asya.cuwq || this.asya.cuwo == null || this.asya.cuwp == null || this.asya.asxy.cuwn == null) {
            return;
        }
        int n = this.asya.cuwo.bbks.pca();
        if (n < 0 || n == this.asya.cuwp.cuwx) {
            return;
        }
        this.asya.asxy.cuwn.aqu(this.asya.cuwp.cuwu, n);
    }
}

