// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFRectangle;

class fvr
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ esa gVi;

    fvr(esa esa2) {
        this.gVi = esa2;
    }

    @Override
    public final void w() {
        if (!s && !esa.a(this.gVi)) {
            throw new AssertionError();
        }
        SFRectangle sFRectangle = esa.b(this.gVi).bdJ();
        this.gVi.k(sFRectangle);
    }

    static {
        s = !esa.class.desiredAssertionStatus();
    }
}

