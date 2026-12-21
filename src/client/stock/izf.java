// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class izf
implements ndk {
    static final /* synthetic */ boolean asvn;
    final /* synthetic */ ize asvo;

    izf(ize ize2) {
        this.asvo = ize2;
    }

    @Override
    public final void observeEvent() {
        if (!asvn && !this.asvo.Initialized) {
            throw new AssertionError();
        }
        boolean bl = this.asvo.asvh.ptk();
        bl = !bl;
        this.asvo.nqr().aofq.bep(bl);
    }

    static {
        asvn = !ize.class.desiredAssertionStatus();
    }
}

