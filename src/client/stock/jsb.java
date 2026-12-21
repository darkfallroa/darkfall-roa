// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jsb
extends hpd {
    private final ndk avsz = new jsc(this);

    public jsb(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "AREAINFO", 204, lll.bddx);
        this.bdb(true);
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.amlx.anow;
        SFSize sFSize = new SFSize(400, 610);
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.ange, sFSize);
        hus hus2 = new hus(this.amlx, null, sFPoint, sFSize, hvf2, new kea[0]);
        hzx hzx2 = new hzx(this.amlx, null, sFPoint, sFSize, this.amlx.mfz().aofz);
        hus2.aaz(hzx2);
        return hus2;
    }

    private void bdb(boolean bl) {
    }

    static /* synthetic */ SFGuiDarkfall aaa(jsb jsb2) {
        return jsb2.amlx;
    }
}

