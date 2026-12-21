// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qwg
extends hox {
    public qwg(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "BENEATHTHEROOTSWINDOW", 4, null);
    }

    @Override
    protected kel mfg() {
        kek kek2 = new kek(null, SFColorRGBA.COLORSHIFT_NEUTRAL, this.amkp.awtk.awqx, this.amkp.awtk.awqu, this.amkp.awtk.awqy);
        kel kel2 = new kel(this.amkp, null, new SFPoint(60, 120), new SFSize(280, 170), kek2, new kei(true));
        qwh qwh2 = new qwh(this.amkp);
        kel2.aba(qwh2);
        return kel2;
    }
}

