// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class sec
implements ndk {
    static final /* synthetic */ boolean cuym;
    final /* synthetic */ qqf cuyn;

    sec(qqf qqf2) {
        this.cuyn = qqf2;
    }

    @Override
    public final void observeEvent() {
        if (!cuym && !this.cuyn.chbw) {
            throw new AssertionError();
        }
        this.cuyn.nrr();
    }

    static {
        cuym = !qqf.class.desiredAssertionStatus();
    }
}

