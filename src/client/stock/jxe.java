// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jxe
extends hpd {
    public final SFGuiDarkfall awcn;

    public jxe(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "OPTIONS_VIDEO", 286, null);
        this.awcn = sFGuiDarkfall;
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.amlx.anpi;
        hpi hpi2 = new hpi(this);
        SFSize sFSize = this.amlx.annr.anhp;
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.anho, sFSize);
        hus hus2 = new hus(this.amlx, null, sFPoint, sFSize, hvf2, new ked(this.amlx.annr.anhq, this.amlx.annr.anhr), new hvc(nfb.bqnf), new kec(hpi2), new hvd(true), new hva(this.cxe(256)));
        koz koz2 = new koz((kbr)this.amlx, null, SFPoint.ZERO, hus2.pcy(), this.amlx.axaw, true, true, true, true, (ndk)hpi2, nfb.bqyk.fjh());
        hus2.aaz(koz2);
        kai kai2 = new kai(koz2, ((SFGuiManagerDarkfall)this.awcn.bcbv).aogv.avbx, false);
        koz2.aaa(kai2);
        hnf hnf2 = new hnf(this.amlx, null, SFPoint.ZERO, this.amlx.annr.anhs, (dbk)kai2.ouh());
        koz2.aaa(hnf2);
        return hus2;
    }
}

