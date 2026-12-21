// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hmd
implements ndk {
    final /* synthetic */ hmb alwe;

    hmd(hmb hmb2) {
        this.alwe = hmb2;
    }

    @Override
    public final void observeEvent() {
        double d = this.alwe.alvy.mdp().ssl();
        d = Math.min(this.alwe.alvy.mdo().ssl(), d);
        this.alwe.alvy.mdp().ajk(d);
        double d2 = this.alwe.alvy.mdq().ssl();
        d2 = Math.min(d, d2);
        this.alwe.alvy.mdq().ajk(d2);
    }
}

