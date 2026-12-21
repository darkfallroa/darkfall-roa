// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class jtz
extends hpd {
    private final ndk avwu = new jua(this);

    public jtz(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "DYNAMICPORTALMANAGER", 4, null);
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.amlx.anoz;
        hus hus2 = new hus(this.amlx, null, SFPoint.ZERO, SFSize.btwg, hvf2, new hvc(new nly("Dynamic Portal Manager")), new kec(this.avwu), new hvd(true), new hva(this.cxe(256)));
        igr igr2 = new igr(this.amlx, SFPoint.ZERO, this.avwu);
        SFSize sFSize = igr2.ovl();
        sFSize = sFSize.aau(hus2.mpd().aorp.axdw.axud.piq());
        hus2.aak(sFSize);
        hus2.aaz(igr2);
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.anfk, sFSize);
        hus2.abk(sFPoint);
        return hus2;
    }
}

