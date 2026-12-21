// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jtb
extends hpd {
    public jtb(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "COLORCHOOSER", 0, null);
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.amlx.anow;
        int n = SFGamelogicInfo.btdi.size();
        int n2 = (n + 4 - 1) / 4;
        SFSize sFSize = new SFSize(hpj.amqu.W * 4, hpj.amqu.H * n2);
        SFSize sFSize2 = sFSize.aau(hvf2.aorp.axdw.axud.piq());
        hus hus2 = new hus(this.amlx, null, SFPoint.ZERO, sFSize2, hvf2, new ked(sFSize2, sFSize2));
        ias ias2 = new ias(this.amlx, null, SFPoint.ZERO, sFSize);
        hus2.aaz(ias2);
        return hus2;
    }
}

