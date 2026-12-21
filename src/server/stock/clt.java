// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class clt
implements fak {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bcs dJa;

    clt(bcs bcs2) {
        this.dJa = bcs2;
    }

    @Override
    public void a(cef cef2, boolean bl2) {
        if (!s && !bcs.d(this.dJa)) {
            throw new AssertionError();
        }
        if (!s && cef2 != fti.gTs) {
            throw new AssertionError(cef2);
        }
        if (bl2) {
            lqt lqt2 = this.dJa.bAu.blX();
            boolean bl3 = lqt2.getValue();
            bl3 = !bl3;
            lqt2.pi(bl3);
        }
    }

    static {
        s = !bcs.class.desiredAssertionStatus();
    }
}

