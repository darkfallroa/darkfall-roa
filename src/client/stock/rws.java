// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

final class rws
extends kay {
    private final int csnq;
    final /* synthetic */ rwq csnr;

    rws(rwq rwq2, int n) {
        this.csnr = rwq2;
        super(rwq2.csnf, null, new SFPoint(rwq.fne(n), 64), new SFSize(130, 196));
        this.csnq = n;
    }

    @Override
    public void lyq() {
        super.lyq();
        this.csnr.fnf(this.csnq);
    }
}

