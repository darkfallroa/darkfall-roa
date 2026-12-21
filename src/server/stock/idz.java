// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class idz
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ hdt iLN;

    idz(hdt hdt2) {
        this.iLN = hdt2;
    }

    @Override
    public final void w() {
        if (!s && !hdt.a(this.iLN)) {
            throw new AssertionError();
        }
        this.iLN.refresh();
    }

    static {
        s = !hdt.class.desiredAssertionStatus();
    }
}

