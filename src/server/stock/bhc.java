// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class bhc
implements fak {
    static final /* synthetic */ boolean s;
    final /* synthetic */ gze csp;

    bhc(gze gze2) {
        this.csp = gze2;
    }

    @Override
    public final void a(cef cef2, boolean bl2) {
        if (!s && cef2 != fti.gTc) {
            throw new AssertionError();
        }
        if (bl2) {
            gze.b(this.csp).blW().cpt();
        }
    }

    static {
        s = !gze.class.desiredAssertionStatus();
    }
}

