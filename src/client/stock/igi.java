// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class igi
implements kag {
    final /* synthetic */ SFGuiDarkfall aqco;
    final /* synthetic */ igc aqcp;

    igi(igc igc2, SFGuiDarkfall sFGuiDarkfall) {
        this.aqcp = igc2;
        this.aqco = sFGuiDarkfall;
    }

    @Override
    public String mth() {
        return "Paperdoll";
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        return new iof(this.aqco, null, sFSize, this.aqco.mfz().aofz.aums, true, new int[]{SFResourceConstants.ujb}, this.aqcp.aqbw, this.aqcp.aqbx, null, new int[]{sFSize.W - 100});
    }
}

