// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jsz
extends hpd {
    private final SFGuiDarkfall avva;
    private SFGUID ili;
    private final ndk avvb = new jta(this);

    public jsz(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "CLANNAMECHANGE", 4, null);
        this.avva = sFGuiDarkfall;
    }

    public final void bkw(SFGUID sFGUID) {
        this.ili = sFGUID;
    }

    public SFGUID ore() {
        return this.ili;
    }

    @Override
    protected void bax(boolean bl) {
        super.bax(bl);
        if (!bl) {
            this.ili = null;
        }
    }

    @Override
    protected hus mfr() {
        assert (this.ili != null);
        hvf hvf2 = this.amlx.anoz;
        hus hus2 = new hus(this.amlx, null, SFPoint.ZERO, SFSize.btwg, hvf2, new hvc(new nly("Clan Name Change")), new kec(this.avvb), new hvd(true), new hva(this.cxe(256)));
        knj knj2 = new knj(this.avva, SFPoint.ZERO, this.avvb);
        SFSize sFSize = knj2.ovl();
        sFSize = sFSize.aau(hus2.mpd().aorp.axdw.axud.piq());
        hus2.aak(sFSize);
        hus2.aaz(knj2);
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.anfk, sFSize);
        hus2.abk(sFPoint);
        return hus2;
    }
}

