// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Objects;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

final class hxr
extends hpd {
    final /* synthetic */ hxm apaq;

    public hxr(hxm hxm2, SFGuiDarkfall sFGuiDarkfall) {
        this.apaq = hxm2;
        super(sFGuiDarkfall, null, "VitalstatsWindowOptions", 316, null);
    }

    @Override
    protected hus mfr() {
        hpi hpi2 = new hpi(this);
        hus hus2 = new hus(this.apaq.mrc(), null, this.apaq.mrc().annr.amyz, SFSize.btwg, this.apaq.mrc().anpi, new hvc(nfb.bqvk), new kec(hpi2));
        koz koz2 = new koz((kbr)this.amlx, null, SFPoint.ZERO, hus2.pcy(), this.apaq.mrc().axaw, true, true, false, true, (ndk)hpi2, null);
        hus2.aaz(koz2);
        hxs hxs2 = new hxs(this, koz2, this.apaq.mrd(), true);
        koz2.aaa(hxs2);
        SFGuiDarkfall sFGuiDarkfall = this.apaq.mrc();
        Objects.requireNonNull(this.apaq.mrc().annr);
        hoe hoe2 = new hoe(sFGuiDarkfall, null, SFPoint.ZERO, 540, (hop)hxs2.ouh());
        koz2.aaa(hoe2);
        koz2.pkx();
        hus2.mox();
        return hus2;
    }
}

