// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class iyo
implements ndk {
    final /* synthetic */ iyp civw;
    final /* synthetic */ iyk assr;

    iyo(iyk iyk2, iyp iyp2) {
        this.assr = iyk2;
        this.civw = iyp2;
    }

    @Override
    public void observeEvent() {
        if (this.assr.amkp.pad() && this.civw.aopg > 0) {
            this.assr.dai(this.civw.aopg);
        }
    }
}

