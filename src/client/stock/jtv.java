// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jtv
extends hpd {
    public jtv(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "DUEL", 596, null);
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.amlx.anoz;
        SFSize sFSize = this.amlx.annr.anii.aau(hvf2.aorp.axdw.axud.piq());
        hus hus2 = new hus(this.amlx, null, this.amlx.aae(this.amlx.annr.anij, sFSize), sFSize, hvf2, new hvc(nfb.bqtl), new hvd(true), new hva(this.cxe(256)));
        jbv jbv2 = new jbv(this.amlx, null, SFPoint.ZERO, this.amlx.annr.anii);
        hus2.aaz(jbv2);
        return hus2;
    }
}

