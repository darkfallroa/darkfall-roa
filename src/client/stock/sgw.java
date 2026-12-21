// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class sgw
implements kag {
    final /* synthetic */ SFGuiDarkfall cvnk;

    sgw(qql qql2, SFGuiDarkfall sFGuiDarkfall) {
        this.cvnk = sFGuiDarkfall;
    }

    @Override
    public String mth() {
        return nfb.cxyv.fjh();
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        return new qrk(this.cvnk, null, sFPoint, sFSize);
    }
}

