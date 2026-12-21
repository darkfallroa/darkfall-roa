// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFScrollMode;
import spenefett.util.SFDimension;
import spenefett.util.SFDirection1D;

final class lff
implements hcz,
kii {
    public final SFScrollMode jNv;
    public final SFDirection1D jNw;
    public final boolean kWW;
    final /* synthetic */ kfp dEm;

    public lff(kfp kfp2, SFScrollMode sFScrollMode, SFDirection1D sFDirection1D, boolean bl2) {
        this.dEm = kfp2;
        this.jNv = sFScrollMode;
        this.jNw = sFDirection1D;
        this.kWW = bl2;
    }

    @Override
    public final void w() {
        if (this.dEm.XI() == 0) {
            return;
        }
        int n2 = this.dEm.bZp();
        n2 = n2 == -1 ? 0 : kfp.a(this.dEm).a(SFDimension.VERTICAL, this.jNw, this.jNv, n2);
        this.dEm.N(n2, this.kWW);
    }

    @Override
    public final boolean cO() {
        this.w();
        return true;
    }
}

