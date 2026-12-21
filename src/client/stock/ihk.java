// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

final class ihk
implements kag {
    private final String aqgr;
    private final String aqgs;
    final /* synthetic */ ihb aqgt;

    ihk(ihb ihb2, String string, String string2) {
        this.aqgt = ihb2;
        this.aqgr = string;
        this.aqgs = string2;
    }

    @Override
    public String mth() {
        return this.aqgr;
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        return new ihf(this.aqgt, this.aqgt.aqfv, null, sFPoint, sFSize, ihb.baw(this.aqgs));
    }
}

