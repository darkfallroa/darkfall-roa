// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class igh
implements kag {
    final /* synthetic */ SFGuiDarkfall aqcm;
    final /* synthetic */ igc aqcn;

    igh(igc igc2, SFGuiDarkfall sFGuiDarkfall) {
        this.aqcn = igc2;
        this.aqcm = sFGuiDarkfall;
    }

    @Override
    public String mth() {
        return "Backpack";
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        return new iof(this.aqcm, null, sFSize, this.aqcm.mfz().aofz.aumq, false, new int[]{SFResourceConstants.ujb}, this.aqcn.aqbw, this.aqcn.aqbx, null, new int[]{sFSize.W - 100});
    }
}

