// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFScrollMode;
import spenefett.util.SFDimension;
import spenefett.util.SFDirection1D;

final class kcu
implements ndk,
ndn {
    public final SFScrollMode axpy;
    public final SFDirection1D axpz;
    public final boolean axqa;
    final /* synthetic */ kco axqb;

    public kcu(kco kco2, SFScrollMode sFScrollMode, SFDirection1D sFDirection1D, boolean bl) {
        this.axqb = kco2;
        this.axpy = sFScrollMode;
        this.axpz = sFDirection1D;
        this.axqa = bl;
    }

    @Override
    public final void observeEvent() {
        if (this.axqb.pbx() == 0) {
            return;
        }
        int n = this.axqb.pbs();
        n = n == -1 ? 0 : this.axqb.axpr.aaa(SFDimension.VERTICAL, this.axpz, this.axpy, n);
        this.axqb.abi(n, this.axqa);
    }

    @Override
    public final boolean lwu() {
        this.observeEvent();
        return true;
    }
}

