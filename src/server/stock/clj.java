// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class clj
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bcs dJa;

    clj(bcs bcs2) {
        this.dJa = bcs2;
    }

    @Override
    public final void w() {
        if (!s && !bcs.d(this.dJa)) {
            throw new AssertionError();
        }
        this.dJa.IX();
    }

    static {
        s = !bcs.class.desiredAssertionStatus();
    }
}

