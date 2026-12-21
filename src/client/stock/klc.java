// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class klc
implements ndk {
    final /* synthetic */ kkw ayzs;

    klc(kkw kkw2) {
        this.ayzs = kkw2;
    }

    @Override
    public void observeEvent() {
        --this.ayzs.aoyf;
        if (this.ayzs.aoyf < 0) {
            this.ayzs.aoyf = this.ayzs.zqq.length - 1;
        }
        this.ayzs.aoyk.aag(new nkh(640, 480, "gui/character_alteration/" + this.ayzs.zqq[this.ayzs.aoyf] + ".dds"));
    }
}

