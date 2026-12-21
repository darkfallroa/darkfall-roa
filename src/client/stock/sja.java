// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class sja
extends hox {
    private static final int cvzv = 60;

    public sja(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "RUNECONQUESTWINDOW", 516, null);
    }

    @Override
    protected kel mfg() {
        kek kek2 = new kek(null, SFColorRGBA.COLORSHIFT_NEUTRAL, this.amkp.awtk.awqx, this.amkp.awtk.awqu, this.amkp.awtk.awqy);
        kel kel2 = new kel(this.amkp, null, new SFPoint(100, 50), new SFSize(260, 252), kek2, new kei(true));
        kel2.aba(new slz(this.amkp));
        return kel2;
    }
}

