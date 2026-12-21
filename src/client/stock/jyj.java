// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class jyj
extends hpd {
    public ndk awat = new jyk(this);

    public jyj(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "VITALSTATSMOUNT", 319, lll.bddg);
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = jyj.aah(this.amlx);
        SFSize sFSize = this.amlx.annr.crhe;
        sFSize = sFSize.aau(jyj.aah((SFGuiDarkfall)this.amlx).aorp.axdw.axud.piq());
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.crho, sFSize);
        hxt hxt2 = new hxt(this.amlx, null, sFPoint, sFSize, hvf2, this.cxe(256), this.awat);
        jaz jaz2 = new jaz(this.amlx, null, SFPoint.ZERO, this.amlx.annr.crhe);
        hxt2.aaz(jaz2);
        return hxt2;
    }

    public static hvf aah(SFGuiDarkfall sFGuiDarkfall) {
        return sFGuiDarkfall.anox;
    }

    final hxt osr() {
        return (hxt)this.mfl();
    }
}

