// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class klb
implements ndk {
    final /* synthetic */ kkw ayzr;

    klb(kkw kkw2) {
        this.ayzr = kkw2;
    }

    @Override
    public void observeEvent() {
        ++this.ayzr.aoyf;
        if (this.ayzr.aoyf == this.ayzr.zqq.length) {
            this.ayzr.aoyf = 0;
        }
        this.ayzr.aoyk.aag(new nkh(640, 480, "gui/character_alteration/" + this.ayzr.zqq[this.ayzr.aoyf] + ".dds"));
    }
}

