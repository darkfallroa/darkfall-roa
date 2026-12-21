// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class clv
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bcs dJa;

    clv(bcs bcs2) {
        this.dJa = bcs2;
    }

    public void f(iya iya2) {
        if (!s && !bcs.d(this.dJa)) {
            throw new AssertionError();
        }
        if (iya2 instanceof gyt) {
            this.dJa.bAu.i(iya2);
        } else if (iya2 instanceof lzf) {
            this.dJa.bAv.i(iya2);
        }
    }

    static {
        s = !bcs.class.desiredAssertionStatus();
    }
}

