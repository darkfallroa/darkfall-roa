// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Objects;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

final class qqc
extends hpd {
    final /* synthetic */ hwu chbb;

    public qqc(hwu hwu2, SFGuiDarkfall sFGuiDarkfall) {
        this.chbb = hwu2;
        super(sFGuiDarkfall, null, "PartyVitalstatsWindowOptions", 316, null);
    }

    @Override
    protected hus mfr() {
        hpi hpi2 = new hpi(this);
        hus hus2 = new hus(this.chbb.lyt(), null, this.chbb.lyt().annr.amyz, SFSize.btwg, this.chbb.lyt().anpi, new hvc(nfb.bqvk), new kec(hpi2));
        koz koz2 = new koz((kbr)this.amlx, null, SFPoint.ZERO, hus2.pcy(), this.chbb.lyt().axaw, true, true, false, true, (ndk)hpi2, null);
        hus2.aaz(koz2);
        kai kai2 = new kai(koz2, this.chbb.lyt().anvb.vfe(), true);
        koz2.aaa(kai2);
        SFGuiDarkfall sFGuiDarkfall = this.chbb.lyt();
        Objects.requireNonNull(this.chbb.lyt().annr);
        hoe hoe2 = new hoe(sFGuiDarkfall, null, SFPoint.ZERO, 540, (hop)kai2.ouh(), true);
        koz2.aaa(hoe2);
        koz2.pkx();
        hus2.mox();
        return hus2;
    }
}

