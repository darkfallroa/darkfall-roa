// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class sdx
implements ndk {
    static final /* synthetic */ boolean cuws;
    final /* synthetic */ izv cuwt;

    sdx(izv izv2) {
        this.cuwt = izv2;
    }

    @Override
    public final void observeEvent() {
        if (!cuws && !this.cuwt.amkw) {
            throw new AssertionError();
        }
        this.cuwt.asxy.psm();
    }

    static {
        cuws = !izt.class.desiredAssertionStatus();
    }
}

