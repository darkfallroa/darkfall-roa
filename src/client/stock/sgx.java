// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class sgx
implements kag {
    final /* synthetic */ SFGuiDarkfall cvnl;

    sgx(qql qql2, SFGuiDarkfall sFGuiDarkfall) {
        this.cvnl = sFGuiDarkfall;
    }

    @Override
    public String mth() {
        return nfb.cxyw.fjh();
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        return new qrm(this.cvnl, null, sFPoint, sFSize);
    }
}

