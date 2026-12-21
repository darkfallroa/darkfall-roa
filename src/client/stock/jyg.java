// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jyg
extends hox {
    public jyg(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "VILLAGECONTROLWINDOW", 4, null);
    }

    @Override
    protected kel mfg() {
        kek kek2 = new kek(null, SFColorRGBA.COLORSHIFT_NEUTRAL, this.amkp.awtk.awqx, this.amkp.awtk.awqu, this.amkp.awtk.awqy);
        kel kel2 = new kel(this.amkp, null, new SFPoint(100, 50), new SFSize(200, 340), kek2, new kei(true));
        lav lav2 = new lav(this.amkp);
        kel2.aba(lav2);
        return kel2;
    }
}

