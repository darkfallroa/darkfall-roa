// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jwz
extends hpd {
    public final SFGuiDarkfall awcm;

    public jwz(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "OPTIONS_AUDIO", 286, null);
        this.awcm = sFGuiDarkfall;
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.amlx.anpi;
        hpi hpi2 = new hpi(this);
        SFSize sFSize = this.amlx.annr.anhu;
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.anht, sFSize);
        hus hus2 = new hus(this.amlx, null, sFPoint, sFSize, hvf2, new ked(this.amlx.annr.anhv, this.amlx.annr.anhw), new hvc(nfb.bqng), new kec(hpi2), new hvd(true), new hva(this.cxe(256)));
        koz koz2 = new koz((kbr)this.amlx, null, SFPoint.ZERO, hus2.pcy(), this.amlx.axaw, true, true, false, true, (ndk)hpi2, nfb.bqyl.fjh());
        hus2.aaz(koz2);
        kai kai2 = new kai(koz2, ((SFGuiManagerDarkfall)this.awcm.bcbv).aogw.aujl, false);
        koz2.aaa(kai2);
        hkw hkw2 = new hkw(this.amlx, null, SFPoint.ZERO, this.amlx.annr.anhx, (bhb)kai2.ouh());
        koz2.aaa(hkw2);
        return hus2;
    }
}

