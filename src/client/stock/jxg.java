// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class jxg
extends hpd {
    public jxg(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "PLAYERSTATS", 276, lll.bddb);
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.amlx.anoz;
        SFSize sFSize = this.amlx.annr.amzg.btxx;
        sFSize = sFSize.aau(hvf2.aorp.axdw.axud.piq());
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.angc, sFSize);
        hpi hpi2 = new hpi(this);
        hus hus2 = new hus(this.amlx, null, sFPoint, sFSize, hvf2, new hvc(nfb.brer), new kec(hpi2), new hvd(true), new hva(this.cxe(256)));
        iuy iuy2 = new iuy(this.amlx, null, SFPoint.ZERO, this.amlx.annr.amzg.btxx);
        hus2.aaz(iuy2);
        return hus2;
    }
}

