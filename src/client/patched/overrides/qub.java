// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qub
extends hpd {
    public qub(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "PVEMASTERY", 276, lll.cipr);
    }

    protected hus mfr() {
        hvf hvf2 = this.amlx.anoz;
        SFSize sFSize = qto.cikd;
        sFSize = sFSize.aau(hvf2.aorp.axdw.axud.piq());
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.angc, sFSize);
        hpi hpi2 = new hpi((hpd)this);
        hus hus2 = new hus(this.amlx, null, sFPoint, sFSize, hvf2, new kea[]{new hvc(nfb.cipz), new kec((ndk)hpi2), new hvd(true), new hva(this.cxe(256))});
        qto qto2 = new qto(this.amlx, null, SFPoint.ZERO, qto.cikd);
        hus2.aaz((SFComponent)qto2);
        return hus2;
    }
}

