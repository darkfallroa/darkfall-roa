// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class cje
implements kii {
    static final /* synthetic */ boolean s;
    final /* synthetic */ hcl dGz;

    cje(hcl hcl2) {
        this.dGz = hcl2;
    }

    @Override
    public final boolean cO() {
        if (!s && !hcl.a(this.dGz)) {
            throw new AssertionError();
        }
        this.dGz.cancel();
        return true;
    }

    static {
        s = !hcl.class.desiredAssertionStatus();
    }
}

