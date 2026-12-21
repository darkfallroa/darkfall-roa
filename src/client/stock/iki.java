// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class iki
extends leg {
    final /* synthetic */ ijx aqqh;

    public iki(ijx ijx2, kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lem lem2, double d, double d2, double d3, int n, double d4) {
        this.aqqh = ijx2;
        super(kbr2, string, sFPoint, sFSize, lem2, d, d2, d3, n, d4);
    }

    @Override
    protected void mtz() {
        super.mtz();
        this.aqqh.mtx();
    }
}

