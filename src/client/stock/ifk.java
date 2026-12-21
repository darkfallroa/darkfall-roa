// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ifk
implements ndk {
    static final /* synthetic */ boolean apzh;
    final /* synthetic */ ifj apzi;

    ifk(ifj ifj2) {
        this.apzi = ifj2;
    }

    @Override
    public final void observeEvent() {
        if (!apzh && !this.apzi.Initialized) {
            throw new AssertionError();
        }
        int n = this.apzi.ovj().ovt();
        this.apzi.aak(this.apzi.cyr(n));
        this.apzi.myi();
    }

    static {
        apzh = !ifj.class.desiredAssertionStatus();
    }
}

