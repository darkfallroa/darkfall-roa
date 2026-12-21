// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ihg
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ amh fzL;

    ihg(amh amh2) {
        this.fzL = amh2;
    }

    @Override
    public final void w() {
        if (!s && !amh.h(this.fzL)) {
            throw new AssertionError();
        }
        boolean bl2 = this.fzL.aHE.ceG().getValue();
        amh.i(this.fzL).lv(bl2);
    }

    static {
        s = !amh.class.desiredAssertionStatus();
    }
}

