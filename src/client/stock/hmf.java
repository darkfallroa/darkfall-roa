// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hmf
implements ndk {
    final /* synthetic */ hmb crdo;

    hmf(hmb hmb2) {
        this.crdo = hmb2;
    }

    @Override
    public final void observeEvent() {
        double d = this.crdo.alvy.mdp().ssl();
        d = Math.max(this.crdo.alvy.mdq().ssl(), d);
        this.crdo.alvy.mdp().ajk(d);
        double d2 = this.crdo.alvy.mdo().ssl();
        d2 = Math.max(d2, this.crdo.alvy.mdp().ssl());
        this.crdo.alvy.mdo().ajk(d2);
    }
}

