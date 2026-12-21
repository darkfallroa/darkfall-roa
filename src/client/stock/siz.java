// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class siz
extends hpd {
    public siz(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "PETCOLLECTION", 276, lll.cxda);
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.amlx.anoz;
        SFSize sFSize = scg.cuil;
        sFSize = sFSize.aau(hvf2.aorp.axdw.axud.piq());
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.angk, sFSize);
        hpi hpi2 = new hpi(this);
        hus hus2 = new hus(this.amlx, null, sFPoint, sFSize, hvf2, new hvc(new nmc("pet_collection_title")), new kec(hpi2), new hvd(true), new hva(this.cxe(256)));
        scg scg2 = new scg(this.amlx, null, SFPoint.ZERO, scg.cuil);
        hus2.aaz(scg2);
        return hus2;
    }
}

