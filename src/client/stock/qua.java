// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qua
extends hpd {
    public qua(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "MASTERYTREE", 276, lll.cips);
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.amlx.anoz;
        SFSize sFSize = qti.ciif;
        sFSize = sFSize.aau(hvf2.aorp.axdw.axud.piq());
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.angc, sFSize);
        hpi hpi2 = new hpi(this);
        hus hus2 = new hus(this.amlx, null, sFPoint, sFSize, hvf2, new hvc(nfb.ciqa), new kec(hpi2), new hvd(true), new hva(this.cxe(256)));
        qti qti2 = new qti(this.amlx, null, SFPoint.ZERO, qti.ciif);
        hus2.aaz(qti2);
        return hus2;
    }
}

