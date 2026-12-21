// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class cjg
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ hcl dGz;

    cjg(hcl hcl2) {
        this.dGz = hcl2;
    }

    @Override
    public final void w() {
        if (!s && !hcl.a(this.dGz)) {
            throw new AssertionError();
        }
        hcl.a(this.dGz, !hcl.c(this.dGz));
        hcl.d(this.dGz).p(hcl.c(this.dGz));
        for (int i2 = 0; i2 < hcl.b(this.dGz).length; ++i2) {
            if (!hcl.b((hcl)this.dGz)[i2].llL) continue;
            hcl.e(this.dGz)[i2].pv(hcl.c(this.dGz));
        }
    }

    static {
        s = !hcl.class.desiredAssertionStatus();
    }
}

