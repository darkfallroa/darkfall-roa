// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hme
implements ndk {
    final /* synthetic */ hmb alwf;

    hme(hmb hmb2) {
        this.alwf = hmb2;
    }

    @Override
    public final void observeEvent() {
        double d = this.alwf.alvy.mdo().ssl();
        d = Math.max(d, this.alwf.alvy.mdp().ssl());
        this.alwf.alvy.mdo().ajk(d);
        double d2 = this.alwf.alvy.mdq().ssl();
        d2 = Math.min(this.alwf.alvy.mdp().ssl(), d2);
        this.alwf.alvy.mdq().ajk(d2);
    }
}

