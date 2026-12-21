// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ikm
implements ndk {
    static final /* synthetic */ boolean aqri;
    final /* synthetic */ ikk aqrj;

    ikm(ikk ikk2) {
        this.aqrj = ikk2;
    }

    @Override
    public final void observeEvent() {
        if (!aqri && !this.aqrj.Initialized) {
            throw new AssertionError();
        }
        if (!aqri && this.aqrj.apbi == null) {
            throw new AssertionError();
        }
        kup kup2 = (kup)this.aqrj.apbi.pcu();
        ikq ikq2 = (ikq)kup2.pop();
        this.aqrj.nbr().anvb.mdj().bqe(!kup2.poo());
        this.aqrj.apbi = null;
        kuw kuw2 = kup2.poq();
        if (kuw2 == ikk.aqqp) {
            this.aqrj.aak(ikq2.aqrn);
        }
        this.aqrj.aqqw = null;
    }

    static {
        aqri = !ikk.class.desiredAssertionStatus();
    }
}

