// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class sgv
implements kag {
    final /* synthetic */ SFGuiDarkfall cvnj;

    sgv(qql qql2, SFGuiDarkfall sFGuiDarkfall) {
        this.cvnj = sFGuiDarkfall;
    }

    @Override
    public String mth() {
        return nfb.cxyu.fjh();
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        return new qri(this.cvnj, null, sFPoint, sFSize);
    }
}

