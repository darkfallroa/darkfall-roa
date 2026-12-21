// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class isd
implements ndk {
    static final /* synthetic */ boolean arts;
    final /* synthetic */ isb artt;

    isd(isb isb2) {
        this.artt = isb2;
    }

    @Override
    public final void observeEvent() {
        if (!arts && !this.artt.Initialized) {
            throw new AssertionError();
        }
        boolean bl = this.artt.njo().anvb.mcw().mek().sse();
        this.artt.bcq(bl);
    }

    static {
        arts = !isb.class.desiredAssertionStatus();
    }
}

