// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class jut
extends hpd {
    public jut(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "INSPECTOR", 284, null);
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.amlx.anpi;
        SFSize sFSize = this.amlx.annr.amtl;
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.angb, sFSize);
        hpi hpi2 = new hpi(this);
        hus hus2 = new hus(this.amlx, null, sFPoint, sFSize, hvf2, new ked(this.amlx.annr.amtm, this.amlx.annr.amtn), new hvc(new nly("Inspector")), new kec(hpi2), new hvd(true), new hva(this.cxe(256)));
        hkj hkj2 = new hkj(this.amlx.axar, this.amlx.axad, this.amlx.axch, this.amlx.awyx, this.amlx.awtk.awsb, this.amlx.awtk.awkl, 16, this.amlx.awub, this.amlx.awub, this.amlx.axcy, this.amlx.awtk.awkl, this.amlx.axba, this.amlx.axbq, 250, 170, 150, 600);
        sFSize = sFSize.aav(hvf2.aorp.axdw.axud.piq());
        hki hki2 = new hki(this.amlx, null, SFPoint.ZERO, sFSize, hkj2, hpi2, this.amlx.mfz().aofw.aveb);
        hus2.aaz(hki2);
        return hus2;
    }
}

