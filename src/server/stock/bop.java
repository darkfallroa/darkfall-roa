// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class bop
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ atf cIr;

    bop(atf atf2) {
        this.cIr = atf2;
    }

    @Override
    public final void w() {
        lmh lmh2;
        bet bet2;
        if (!s && !atf.a(this.cIr)) {
            throw new AssertionError();
        }
        if (!s && atf.b(this.cIr) == null) {
            throw new AssertionError();
        }
        fav fav2 = atf.c(this.cIr);
        if (!fav2.isCompleted()) {
            bet2 = null;
            lmh2 = null;
        } else {
            lmh2 = fav2.aLK();
            jjt jjt2 = (jjt)fav2.aHR();
            bet2 = jjt2.bbp;
        }
        atf.a(this.cIr, false);
        atf.a(this.cIr, null);
        if (lmh2 == null) {
            return;
        }
        atf.a(this.cIr, lmh2);
        atf.a(this.cIr, bet2);
        this.cIr.fvt.JP.a(atf.d(this.cIr));
    }

    static {
        s = !atf.class.desiredAssertionStatus();
    }
}

