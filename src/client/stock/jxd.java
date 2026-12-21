// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Objects;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class jxd
extends hpd {
    public jxd(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "OPTIONS_INPUT", 286, null);
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.amlx.anpi;
        hpi hpi2 = new hpi(this);
        SFSize sFSize = this.amlx.annr.anha;
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.angz, sFSize);
        hus hus2 = new hus(this.amlx, null, sFPoint, sFSize, hvf2, new ked(this.amlx.annr.anhb, this.amlx.annr.anhc), new hvc(nfb.bqnd), new kec(hpi2), new hvd(true), new hva(this.cxe(256)));
        koz koz2 = new koz((kbr)this.amlx, null, SFPoint.ZERO, hus2.pcy(), this.amlx.axaw, true, true, true, true, (ndk)hpi2, nfb.bqwq.fjh());
        hus2.aaz(koz2);
        kai kai2 = new kai(koz2, this.amlx.anuj, false);
        koz2.aaa(kai2);
        Objects.requireNonNull(this.amlx.annr);
        hmw hmw2 = new hmw(this.amlx, null, SFPoint.ZERO, 396, (llm)kai2.ouh());
        koz2.aaa(hmw2);
        return hus2;
    }
}

