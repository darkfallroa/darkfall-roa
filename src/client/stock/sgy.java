// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class sgy
implements kag {
    final /* synthetic */ SFGuiDarkfall cvnm;

    sgy(qql qql2, SFGuiDarkfall sFGuiDarkfall) {
        this.cvnm = sFGuiDarkfall;
    }

    @Override
    public String mth() {
        return nfb.cyai.fjh();
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        return new shx(this.cvnm, null, sFPoint, sFSize);
    }
}

