// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class idq
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ hdt iLN;

    idq(hdt hdt2) {
        this.iLN = hdt2;
    }

    @Override
    public final void w() {
        if (!s && !hdt.a(this.iLN)) {
            throw new AssertionError();
        }
        int n2 = this.iLN.aFV().getWidth();
        this.iLN.e(hdt.a(this.iLN, n2));
        hdt.b(this.iLN);
    }

    static {
        s = !hdt.class.desiredAssertionStatus();
    }
}

