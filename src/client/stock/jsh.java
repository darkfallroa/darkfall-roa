// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jsh
extends hpd {
    private final SFGuiDarkfall avtr;
    private SFGUID ili;
    private final ndk avts = new jsi(this);

    public jsh(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "CHARACTERALTERATION", 4, null);
        this.avtr = sFGuiDarkfall;
    }

    public final void bku(SFGUID sFGUID) {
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
        hus hus2 = new hus(this.amlx, null, SFPoint.ZERO, SFSize.btwg, hvf2, new hvc(nfb.brxx), new kec(this.avts), new hvd(true), new hva(this.cxe(256)));
        kkw kkw2 = new kkw(this.avtr, SFPoint.ZERO, this.avts);
        SFSize sFSize = kkw2.ovl();
        sFSize = sFSize.aau(hus2.mpd().aorp.axdw.axud.piq());
        hus2.aak(sFSize);
        hus2.aaz(kkw2);
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.anfk, sFSize);
        hus2.abk(sFPoint);
        return hus2;
    }
}

