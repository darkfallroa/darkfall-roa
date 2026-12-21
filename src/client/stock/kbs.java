// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kbs
implements ndk {
    static final /* synthetic */ boolean axmj;
    final /* synthetic */ kbr axmk;

    kbs(kbr kbr2) {
        this.axmk = kbr2;
    }

    @Override
    public final void observeEvent() {
        if (!axmj && !this.axmk.amkw) {
            throw new AssertionError();
        }
        if (this.axmk.axlr == null) {
            this.axmk.lzu();
        }
    }

    static {
        axmj = !kbr.class.desiredAssertionStatus();
    }
}

