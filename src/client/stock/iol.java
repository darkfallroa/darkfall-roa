// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class iol
implements kag {
    final /* synthetic */ lbb arhb;
    final /* synthetic */ iok arhc;

    iol(iok iok2, lbb lbb2) {
        this.arhc = iok2;
        this.arhb = lbb2;
    }

    @Override
    public String mth() {
        return nfb.brsq.fjh();
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        return new kui(this.arhc.nde(), "paperdoll tab", SFPoint.ZERO, new SFSize(521, 710), this.arhb, this.arhc.argz, null);
    }
}

