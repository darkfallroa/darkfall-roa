// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class rbe
implements ndk {
    final /* synthetic */ jbb ckve;

    rbe(jbb jbb2) {
        this.ckve = jbb2;
    }

    @Override
    public void observeEvent() {
        this.ckve.ckur = this.ckve.ckur == 2 ? 0 : 2;
        this.ckve.imx();
    }
}

