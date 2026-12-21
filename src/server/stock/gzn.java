// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class gzn
implements fak {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bcs dJa;

    gzn(bcs bcs2) {
        this.dJa = bcs2;
    }

    @Override
    public final void a(cef cef2, boolean bl2) {
        if (!s && !bcs.d(this.dJa)) {
            throw new AssertionError();
        }
        if (!s && cef2 != fti.gSY) {
            throw new AssertionError();
        }
        if (bl2) {
            this.dJa.cN().zA();
        }
    }

    static {
        s = !bcs.class.desiredAssertionStatus();
    }
}

