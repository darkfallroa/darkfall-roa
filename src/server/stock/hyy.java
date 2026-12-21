// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hyy
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ hiq iGt;

    hyy(hiq hiq2) {
        this.iGt = hiq2;
    }

    @Override
    public final void w() {
        if (!s && !hiq.a(this.iGt)) {
            throw new AssertionError();
        }
        this.iGt.KZ();
        this.iGt.La();
    }

    static {
        s = !hiq.class.desiredAssertionStatus();
    }
}

