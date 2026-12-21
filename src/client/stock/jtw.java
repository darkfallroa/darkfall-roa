// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jtw
extends hox {
    public jtw(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "DUELOVERLAYWINDOW", 0, null);
    }

    @Override
    protected kel mfg() {
        kek kek2 = new kek(null, SFColorRGBA.COLORSHIFT_NEUTRAL, this.amkp.awtk.awqx, this.amkp.awtk.awqu, this.amkp.awtk.awqy);
        kel kel2 = new kel(this.amkp, null, new SFPoint(50, 50), new SFSize(564, 128), kek2, new kew(true), new kei(true));
        kel2.aba(new jcm(this.amkp, null, SFPoint.ZERO, kel2.ovl().dye(32)));
        return kel2;
    }
}

