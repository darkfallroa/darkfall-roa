// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class rbi
extends hpd {
    public final SFGuiDarkfall ckvi;
    private static final SFSize ckvj = new SFSize(470, 300);
    private static final SFSize ckvk = new SFSize(360, 200);
    private static final SFSize ckvl = new SFSize(700, 460);

    public rbi(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "OPTIONS_VOICE", 284, null);
        this.ckvi = sFGuiDarkfall;
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.amlx.anpi;
        hpi hpi2 = new hpi(this);
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.anht, ckvj);
        hus hus2 = new hus(this.amlx, null, sFPoint, ckvj, hvf2, new ked(ckvk, ckvl), new hvc(new nmc("Voice Options")), new kec(hpi2), new hvd(true), new hva(this.cxe(256)));
        koz koz2 = new koz((kbr)this.amlx, null, SFPoint.ZERO, hus2.pcy(), this.amlx.axaw, true, true, false, true, (ndk)hpi2, nfb.bqyl.fjh());
        hus2.aaz(koz2);
        kai kai2 = new kai(koz2, ((SFGuiManagerDarkfall)this.ckvi.bcbv).aogw.aujl, false);
        koz2.aaa(kai2);
        hkw hkw2 = hkw.aaa(this.amlx, null, SFPoint.ZERO, this.amlx.annr.anhx, (bhb)kai2.ouh());
        koz2.aaa(hkw2);
        return hus2;
    }
}

