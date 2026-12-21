// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class siu
extends hpd {
    private final SFGuiDarkfall cvzd;
    private SFGUID ili;
    private final ndk cvze = new siv(this);

    public siu(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "GAMETIMEGIFT", 4, null);
        this.cvzd = sFGuiDarkfall;
    }

    public final void bye(SFGUID sFGUID) {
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
        hus hus2 = new hus(this.amlx, null, SFPoint.ZERO, SFSize.btwg, this.amlx.anoz, new hvc(nfb.cyil), new kec(this.cvze), new hvd(true), new hva(this.cxe(256)));
        ryw ryw2 = new ryw(this.cvzd, SFPoint.ZERO);
        SFSize sFSize = ryw2.ovl();
        sFSize = sFSize.aau(hus2.mpd().aorp.axdw.axud.piq());
        hus2.aak(sFSize);
        hus2.aaz(ryw2);
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.anfk, sFSize);
        hus2.abk(sFPoint);
        return hus2;
    }
}

