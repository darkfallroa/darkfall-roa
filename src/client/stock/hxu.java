// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Objects;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

final class hxu
extends hpd {
    final /* synthetic */ hxt apau;

    public hxu(hxt hxt2, SFGuiDarkfall sFGuiDarkfall) {
        this.apau = hxt2;
        super(sFGuiDarkfall, null, "VitalstatsWindowOptions", 316, null);
    }

    @Override
    protected hus mfr() {
        hpi hpi2 = new hpi(this);
        hus hus2 = new hus(this.apau.mrf(), null, this.apau.mrf().annr.amyz, SFSize.btwg, this.apau.mrf().anpi, new hvc(nfb.bqvk), new kec(hpi2));
        koz koz2 = new koz((kbr)this.amlx, null, SFPoint.ZERO, hus2.pcy(), this.apau.mrf().axaw, true, true, false, true, (ndk)hpi2, null);
        hus2.aaz(koz2);
        hxv hxv2 = new hxv(this, koz2, this.apau.mrd(), true);
        koz2.aaa(hxv2);
        SFGuiDarkfall sFGuiDarkfall = this.apau.mrf();
        Objects.requireNonNull(this.apau.mrf().annr);
        hoe hoe2 = new hoe(sFGuiDarkfall, null, SFPoint.ZERO, 540, (hop)hxv2.ouh());
        koz2.aaa(hoe2);
        koz2.pkx();
        hus2.mox();
        return hus2;
    }
}

