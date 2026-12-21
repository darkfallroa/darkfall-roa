// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kwk
implements ndn {
    static final /* synthetic */ boolean banz;
    final /* synthetic */ kwh baoa;

    kwk(kwh kwh2) {
        this.baoa = kwh2;
    }

    @Override
    public final boolean lwu() {
        if (!banz && !this.baoa.Initialized) {
            throw new AssertionError();
        }
        this.baoa.banq.bgi(true);
        return true;
    }

    static {
        banz = !kwh.class.desiredAssertionStatus();
    }
}

