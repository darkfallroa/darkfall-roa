// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class qfi
implements ndk {
    final /* synthetic */ qfg ceiv;

    qfi(qfg qfg2) {
        this.ceiv = qfg2;
    }

    @Override
    public void observeEvent() {
        if (this.ceiv.cein == null || !this.ceiv.ceip || this.ceiv.ceim == null) {
            return;
        }
        this.ceiv.ceim.bps(this.ceiv.cein);
    }
}

