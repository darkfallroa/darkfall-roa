// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class jvx
extends hpd {
    public jvx(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "MAIN_MENU", 277, null);
    }

    @Override
    protected hus mfr() {
        SFSize sFSize = new SFSize(80, 300);
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.anfe, sFSize);
        hwa hwa2 = new hwa(this.amlx, null, sFPoint);
        return hwa2;
    }
}

