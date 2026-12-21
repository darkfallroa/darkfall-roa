// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class cmg
implements fak {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bcs dJa;

    cmg(bcs bcs2) {
        this.dJa = bcs2;
    }

    @Override
    public void a(cef cef2, boolean bl2) {
        if (!s && !bcs.d(this.dJa)) {
            throw new AssertionError();
        }
        if (!s && cef2 != fti.gSm) {
            throw new AssertionError(cef2);
        }
        if (bl2) {
            this.dJa.bts();
            bcs.i(this.dJa);
            this.dJa.a(this.dJa.byg.khL);
        }
    }

    static {
        s = !bcs.class.desiredAssertionStatus();
    }
}

