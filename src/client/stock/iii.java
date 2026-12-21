// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class iii
implements ndk {
    static final /* synthetic */ boolean aqke;
    final /* synthetic */ iih aqkf;

    iii(iih iih2) {
        this.aqkf = iih2;
    }

    @Override
    public final void observeEvent() {
        if (!aqke && !this.aqkf.Initialized) {
            throw new AssertionError();
        }
    }

    static {
        aqke = !iih.class.desiredAssertionStatus();
    }
}

