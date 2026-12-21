// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class dwh
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ lxc eIh;

    dwh(lxc lxc2) {
        this.eIh = lxc2;
    }

    @Override
    public final void w() {
        if (!s && !lxc.e(this.eIh)) {
            throw new AssertionError();
        }
        if (this.eIh.fvt.btj() != null) {
            this.eIh.fvt.bti();
        }
        lxc.g(this.eIh).bpa().a(false, lxc.f(this.eIh));
        lxc.a(this.eIh, null);
    }

    static {
        s = !lxc.class.desiredAssertionStatus();
    }
}

