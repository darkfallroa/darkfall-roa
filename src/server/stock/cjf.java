// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class cjf
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ hcl dGz;

    cjf(hcl hcl2) {
        this.dGz = hcl2;
    }

    @Override
    public final void w() {
        if (!s && !hcl.a(this.dGz)) {
            throw new AssertionError();
        }
        hcl.a(this.dGz, hcl.b(this.dGz)[2]);
    }

    static {
        s = !hcl.class.desiredAssertionStatus();
    }
}

