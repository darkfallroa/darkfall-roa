// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ima
implements ndk {
    static final /* synthetic */ boolean aqxo;
    final /* synthetic */ ilx aqxp;

    ima(ilx ilx2) {
        this.aqxp = ilx2;
    }

    @Override
    public final void observeEvent() {
        if (!aqxo && !this.aqxp.Initialized) {
            throw new AssertionError();
        }
        if (!aqxo && this.aqxp.apbi == null) {
            throw new AssertionError();
        }
        kup kup2 = (kup)this.aqxp.apbi.pcu();
        imh imh2 = (imh)kup2.pop();
        this.aqxp.ncw().anvb.mdj().bqe(!kup2.poo());
        this.aqxp.apbi = null;
    }

    static {
        aqxo = !ilx.class.desiredAssertionStatus();
    }
}

