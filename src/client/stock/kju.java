// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.NewWindowComponents.SFComponentBrowseClans;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class kju
implements kag {
    final /* synthetic */ SFGuiDarkfall ayuo;

    kju(kjr kjr2, SFGuiDarkfall sFGuiDarkfall) {
        this.ayuo = sFGuiDarkfall;
    }

    @Override
    public String mth() {
        return nfb.brtc.fjh();
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        return new SFComponentBrowseClans(this.ayuo, null, SFPoint.ZERO, sFSize);
    }
}

