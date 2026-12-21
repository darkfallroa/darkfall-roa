// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class gzr
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bcs dJa;

    gzr(bcs bcs2) {
        this.dJa = bcs2;
    }

    @Override
    public final void w() {
        if (!s && !bcs.d(this.dJa)) {
            throw new AssertionError();
        }
        if (!s && bcs.f(this.dJa) == null) {
            throw new AssertionError();
        }
        bcs.a(this.dJa, null);
    }

    static {
        s = !bcs.class.desiredAssertionStatus();
    }
}

