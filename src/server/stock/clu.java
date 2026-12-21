// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class clu
implements fak {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bcs dJa;

    clu(bcs bcs2) {
        this.dJa = bcs2;
    }

    @Override
    public void a(cef cef2, boolean bl2) {
        if (!s && !bcs.d(this.dJa)) {
            throw new AssertionError();
        }
        if (!s && cef2 != fti.gSj) {
            throw new AssertionError(cef2);
        }
        if (bl2) {
            bcs.a(this.dJa, !bcs.l(this.dJa));
            this.dJa.bAF.ht(bcs.l(this.dJa));
        }
    }

    static {
        s = !bcs.class.desiredAssertionStatus();
    }
}

