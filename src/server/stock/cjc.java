// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class cjc
implements kii {
    static final /* synthetic */ boolean s;
    final /* synthetic */ hcl dGz;

    cjc(hcl hcl2) {
        this.dGz = hcl2;
    }

    @Override
    public final boolean cO() {
        if (!s && !hcl.a(this.dGz)) {
            throw new AssertionError();
        }
        this.dGz.accept();
        return true;
    }

    static {
        s = !hcl.class.desiredAssertionStatus();
    }
}

