// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class kgj
implements kag {
    final /* synthetic */ skx cwib;
    final /* synthetic */ SFGuiDarkfall cwic;

    kgj(kgi kgi2, skx skx2, SFGuiDarkfall sFGuiDarkfall) {
        this.cwib = skx2;
        this.cwic = sFGuiDarkfall;
    }

    @Override
    public String mth() {
        return this.cwib.cwpm.fjh();
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        return new skv(this.cwic, this.cwib, sFSize);
    }
}

