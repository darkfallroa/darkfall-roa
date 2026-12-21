// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class jxa
extends hpd {
    public jxa(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "OPTIONS_BINDINGS", 286, null);
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.amlx.anpi;
        hpi hpi2 = new hpi(this);
        SFSize sFSize = this.amlx.annr.angw;
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.angv, sFSize);
        hus hus2 = new hus(this.amlx, null, sFPoint, sFSize, hvf2, new ked(this.amlx.annr.angx, this.amlx.annr.angy), new hvc(nfb.bqne), new kec(hpi2), new hvd(true), new hva(this.cxe(256)));
        ijb ijb2 = new ijb(this.amlx, null, hus2.pcx(), hus2.pcy(), SFGuiDarkfall.anuk, hpi2);
        hus2.aaz(ijb2);
        return hus2;
    }
}

