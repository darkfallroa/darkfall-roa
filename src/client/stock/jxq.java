// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class jxq
extends hpd {
    public jxq(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "TEST", 12, null);
    }

    @Override
    protected hus mfr() {
        hwx hwx2 = new hwx(this.amlx, "Test Window", new SFPoint(100, 100), new SFSize(100, 100));
        return hwx2;
    }
}

