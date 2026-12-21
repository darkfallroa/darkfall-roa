// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ily
implements ndk {
    static final /* synthetic */ boolean aqxk;
    final /* synthetic */ ilx aqxl;

    ily(ilx ilx2) {
        this.aqxl = ilx2;
    }

    @Override
    public final void observeEvent() {
        if (!aqxk && !this.aqxl.Initialized) {
            throw new AssertionError();
        }
    }

    static {
        aqxk = !ilx.class.desiredAssertionStatus();
    }
}

