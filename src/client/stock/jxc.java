// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class jxc
extends hpd {
    public jxc(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "OPTIONS_GUI", 286, null);
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.amlx.anpi;
        hpi hpi2 = new hpi(this);
        SFSize sFSize = this.amlx.annr.anhf;
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.anhe, sFSize);
        hus hus2 = new hus(this.amlx, null, sFPoint, sFSize, hvf2, new ked(this.amlx.annr.anhg, this.amlx.annr.anhh), new hvc(nfb.bqnh), new kec(hpi2), new hvd(true), new hva(this.cxe(256)));
        koz koz2 = new koz((kbr)this.amlx, null, SFPoint.ZERO, hus2.pcy(), this.amlx.axaw, true, true, false, true, (ndk)hpi2, nfb.bqws.fjh());
        hus2.aaz(koz2);
        kai kai2 = new kai(koz2, this.amlx.anvb, true);
        koz2.aaa(kai2);
        hmb hmb2 = new hmb(this.amlx, null, SFPoint.ZERO, this.amlx.annr.anhi, (hoi)kai2.ouh());
        koz2.aaa(hmb2);
        return hus2;
    }
}

