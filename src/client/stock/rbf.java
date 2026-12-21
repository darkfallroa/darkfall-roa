// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class rbf
implements ndk {
    final /* synthetic */ jbb ckvf;

    rbf(jbb jbb2) {
        this.ckvf = jbb2;
    }

    @Override
    public void observeEvent() {
        this.ckvf.ckuu = this.ckvf.ckuu >= 18 ? 0 : this.ckvf.ckuu + 3;
        this.ckvf.imx();
    }
}

