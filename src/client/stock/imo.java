// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class imo
implements ndk {
    static final /* synthetic */ boolean aqzf;
    final /* synthetic */ iml aqzg;

    imo(iml iml2) {
        this.aqzg = iml2;
    }

    @Override
    public final void observeEvent() {
        if (!aqzf && !this.aqzg.Initialized) {
            throw new AssertionError();
        }
        if (!aqzf && this.aqzg.apbi == null) {
            throw new AssertionError();
        }
        kup kup2 = (kup)this.aqzg.apbi.pcu();
        imt imt2 = (imt)kup2.pop();
        this.aqzg.ncz().anvb.mdj().bqe(!kup2.poo());
        this.aqzg.apbi = null;
        kuw kuw2 = kup2.poq();
        if (kuw2 == iml.aqyj) {
            this.aqzg.aak(imt2.aqzn);
        }
    }

    static {
        aqzf = !iml.class.desiredAssertionStatus();
    }
}

