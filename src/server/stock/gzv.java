// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class gzv
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bcs dJa;

    gzv(bcs bcs2) {
        this.dJa = bcs2;
    }

    @Override
    public final void w() {
        if (!s && !bcs.d(this.dJa)) {
            throw new AssertionError();
        }
        if (!s && bcs.g(this.dJa) == null) {
            throw new AssertionError();
        }
        bcs.b(this.dJa, null);
    }

    static {
        s = !bcs.class.desiredAssertionStatus();
    }
}

