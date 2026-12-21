// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFScrollMode;
import spenefett.util.SFDimension;
import spenefett.util.SFDirection1D;

final class jpr
implements hcz,
kii {
    private final SFDimension jNu;
    private final SFScrollMode jNv;
    private final SFDirection1D jNw;
    static final /* synthetic */ boolean s;
    final /* synthetic */ esa gVi;

    public jpr(esa esa2, SFDimension sFDimension, SFScrollMode sFScrollMode, SFDirection1D sFDirection1D) {
        this.gVi = esa2;
        this.jNu = sFDimension;
        this.jNv = sFScrollMode;
        this.jNw = sFDirection1D;
    }

    @Override
    public final void w() {
        if (!s && !esa.a(this.gVi)) {
            throw new AssertionError();
        }
        this.gVi.a(this.jNu, this.jNv, this.jNw, 1);
    }

    @Override
    public final boolean cO() {
        if (!s && !esa.a(this.gVi)) {
            throw new AssertionError();
        }
        this.gVi.a(this.jNu, this.jNv, this.jNw, 1);
        return true;
    }

    static /* synthetic */ SFDimension a(jpr jpr2) {
        return jpr2.jNu;
    }

    static /* synthetic */ SFScrollMode b(jpr jpr2) {
        return jpr2.jNv;
    }

    static /* synthetic */ SFDirection1D c(jpr jpr2) {
        return jpr2.jNw;
    }

    static {
        s = !esa.class.desiredAssertionStatus();
    }
}

