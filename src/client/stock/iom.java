// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class iom
implements kag {
    final /* synthetic */ iok arhd;

    iom(iok iok2) {
        this.arhd = iok2;
    }

    @Override
    public String mth() {
        return nfb.brsw.fjh();
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        return new lcd(this.arhd.nde(), "modifiers tab", SFPoint.ZERO, sFSize);
    }
}

