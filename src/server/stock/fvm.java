// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class fvm
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ esa gVi;

    fvm(esa esa2) {
        this.gVi = esa2;
    }

    @Override
    public final void w() {
        if (!s && !esa.a(this.gVi)) {
            throw new AssertionError();
        }
        this.gVi.aHO();
    }

    static {
        s = !esa.class.desiredAssertionStatus();
    }
}

