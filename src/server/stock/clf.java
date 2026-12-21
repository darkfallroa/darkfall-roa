// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class clf
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bcs dJa;

    clf(bcs bcs2) {
        this.dJa = bcs2;
    }

    @Override
    public final void w() {
        if (!s && bcs.m(this.dJa) == null) {
            throw new AssertionError();
        }
        this.dJa.bAJ.sN().pi(bcs.m(this.dJa).bpl());
        bcs.a(this.dJa, null);
    }

    static {
        s = !bcs.class.desiredAssertionStatus();
    }
}

