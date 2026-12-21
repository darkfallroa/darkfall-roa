// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hrp
implements ndk {
    static final /* synthetic */ boolean aoax;
    final /* synthetic */ hrn aoay;

    hrp(hrn hrn2) {
        this.aoay = hrn2;
    }

    @Override
    public final void observeEvent() {
        if (!aoax && !this.aoay.amkw) {
            throw new AssertionError();
        }
        this.aoay.mho();
    }

    static {
        aoax = !hrn.class.desiredAssertionStatus();
    }
}

