// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class lct
implements ndn {
    static final /* synthetic */ boolean bbka;
    final /* synthetic */ lcs bbkb;

    lct(lcs lcs2) {
        this.bbkb = lcs2;
    }

    @Override
    public final boolean lwu() {
        if (!bbka && !this.bbkb.Initialized) {
            throw new AssertionError();
        }
        this.bbkb.ptw();
        return true;
    }

    static {
        bbka = !lcs.class.desiredAssertionStatus();
    }
}

