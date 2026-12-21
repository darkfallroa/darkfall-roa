// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ilz
implements ndk {
    static final /* synthetic */ boolean aqxm;
    final /* synthetic */ ilx aqxn;

    ilz(ilx ilx2) {
        this.aqxn = ilx2;
    }

    @Override
    public final void observeEvent() {
        if (!aqxm && !this.aqxn.Initialized) {
            throw new AssertionError();
        }
        hsf hsf2 = this.aqxn.ncu();
        if (hsf2 == null) {
            // empty if block
        }
        this.aqxn.aqvg.bga(hsf2 == null);
        this.aqxn.aaa(hsf2);
        this.aqxn.ydt();
    }

    static {
        aqxm = !ilx.class.desiredAssertionStatus();
    }
}

