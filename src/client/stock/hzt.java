// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class hzt
extends leg {
    final /* synthetic */ hzl aphg;

    public hzt(hzl hzl2, kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lem lem2, double d, double d2, double d3, int n, double d4) {
        this.aphg = hzl2;
        super(kbr2, string, sFPoint, sFSize, lem2, d, d2, d3, n, d4);
    }

    @Override
    protected void mtz() {
        super.mtz();
        this.aphg.mtx();
    }
}

