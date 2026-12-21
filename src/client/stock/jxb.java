// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class jxb
extends hpd {
    public jxb(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "OPTIONS_DEBUG", 286, null);
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.amlx.anpi;
        hpi hpi2 = new hpi(this);
        SFSize sFSize = this.amlx.annr.anin;
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.anim, sFSize);
        hus hus2 = new hus(this.amlx, null, sFPoint, sFSize, hvf2, new ked(this.amlx.annr.anio, this.amlx.annr.anip), new hvc(nfb.bqni), new kec(hpi2), new hvd(true), new hva(this.cxe(256)));
        koz koz2 = new koz((kbr)this.amlx, null, SFPoint.ZERO, hus2.pcy(), this.amlx.axaw, true, true, true, true, (ndk)hpi2, nfb.bqwu.fjh());
        hus2.aaz(koz2);
        kai kai2 = new kai(koz2, this.amlx.mfz().aofn, false);
        koz2.aaa(kai2);
        hlz hlz2 = new hlz(this.amlx, null, SFPoint.ZERO, this.amlx.annr.aniq, (hog)kai2.ouh());
        koz2.aaa(hlz2);
        return hus2;
    }
}

