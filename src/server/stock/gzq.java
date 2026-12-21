// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class gzq
implements fak {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bcs dJa;

    gzq(bcs bcs2) {
        this.dJa = bcs2;
    }

    @Override
    public final void a(cef cef2, boolean bl2) {
        if (!s && !bcs.d(this.dJa)) {
            throw new AssertionError();
        }
        if (!s && cef2 != fti.gSZ) {
            throw new AssertionError();
        }
        if (!s && !kax.nt(bl2)) {
            throw new AssertionError();
        }
    }

    static {
        s = !bcs.class.desiredAssertionStatus();
    }
}

