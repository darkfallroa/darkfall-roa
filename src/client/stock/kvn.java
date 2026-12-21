// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kvn
implements ndk {
    final /* synthetic */ kvl bakg;

    kvn(kvl kvl2) {
        this.bakg = kvl2;
    }

    @Override
    public void observeEvent() {
        int n = this.bakg.bakd.bbks.pca();
        int n2 = ((lcl)this.bakg.baka.get(n)).getType();
        if (this.bakg.bajy == n2) {
            return;
        }
        this.bakg.bakb.aab(this.bakg.bakc, n2);
    }
}

