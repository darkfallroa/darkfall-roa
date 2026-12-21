// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class qpp
implements ndk {
    static final /* synthetic */ boolean cgyz;
    final /* synthetic */ hrs cgza;

    qpp(hrs hrs2) {
        this.cgza = hrs2;
    }

    @Override
    public final void observeEvent() {
        if (!cgyz && !this.cgza.amkw) {
            throw new AssertionError();
        }
        this.cgza.vfk();
    }

    static {
        cgyz = !hrs.class.desiredAssertionStatus();
    }
}

