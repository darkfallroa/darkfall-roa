// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hrt
implements ndk {
    static final /* synthetic */ boolean aobi;
    final /* synthetic */ hrs aobj;

    hrt(hrs hrs2) {
        this.aobj = hrs2;
    }

    @Override
    public final void observeEvent() {
        if (!aobi && !this.aobj.amkw) {
            throw new AssertionError();
        }
        this.aobj.mhq();
    }

    static {
        aobi = !hrs.class.desiredAssertionStatus();
    }
}

