// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class rbd
implements ndk {
    final /* synthetic */ jbb ckvd;

    rbd(jbb jbb2) {
        this.ckvd = jbb2;
    }

    @Override
    public void observeEvent() {
        this.ckvd.ckur = this.ckvd.ckur == 1 ? 0 : 1;
        this.ckvd.imx();
    }
}

