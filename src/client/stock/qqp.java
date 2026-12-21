// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class qqp
implements kag {
    final /* synthetic */ SFGuiDarkfall chdi;

    qqp(qql qql2, SFGuiDarkfall sFGuiDarkfall) {
        this.chdi = sFGuiDarkfall;
    }

    @Override
    public String mth() {
        return nfb.cxyt.fjh();
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        return new qrp(this.chdi, null, sFPoint, sFSize);
    }
}

