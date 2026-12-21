// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kbt
implements ndk {
    static final /* synthetic */ boolean axml;
    final /* synthetic */ kbr axmm;

    kbt(kbr kbr2) {
        this.axmm = kbr2;
    }

    @Override
    public final void observeEvent() {
        if (!axml && !this.axmm.amkw) {
            throw new AssertionError();
        }
        while (this.axmm.axll.size() > 0) {
            nfo nfo2 = (nfo)this.axmm.axll.remove(0);
            nfo2.say();
        }
        if (this.axmm.axly) {
            this.axmm.axly = false;
            if (this.axmm.axlr == null) {
                this.axmm.mgm();
            }
        }
    }

    static {
        axml = !kbr.class.desiredAssertionStatus();
    }
}

