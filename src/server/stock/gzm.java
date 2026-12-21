// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class gzm
implements fak {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bcs dJa;

    gzm(bcs bcs2) {
        this.dJa = bcs2;
    }

    @Override
    public final void a(cef cef2, boolean bl2) {
        if (!s && !bcs.d(this.dJa)) {
            throw new AssertionError();
        }
        if (!s && cef2 != fti.gSX) {
            throw new AssertionError();
        }
        if (bl2) {
            this.dJa.cN().zz();
        }
    }

    static {
        s = !bcs.class.desiredAssertionStatus();
    }
}

