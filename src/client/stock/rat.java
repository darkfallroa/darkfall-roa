// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class rat
extends hpd {
    private final ndk cksd = new rau(this);

    public rat(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "GMPLAYSOUND", 4, null);
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.amlx.anoz;
        hus hus2 = new hus(this.amlx, null, SFPoint.ZERO, SFSize.btwg, hvf2, new hvc(new nmc("Play Sound on Player")), new kec(this.cksd), new hvd(true), new hva(this.cxe(256)));
        rao rao2 = new rao(this.amlx, SFPoint.ZERO);
        SFSize sFSize = rao2.ovl();
        sFSize = sFSize.aau(hus2.mpd().aorp.axdw.axud.piq());
        hus2.aak(sFSize);
        hus2.aaz(rao2);
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.anfk, sFSize);
        hus2.abk(sFPoint);
        return SFDarkfallConfig.dep != null && SFDarkfallConfig.dep.isAdmin() ? hus2 : null;
    }
}

