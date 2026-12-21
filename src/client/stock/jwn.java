// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jwn
extends hpd {
    private final SFGuiDarkfall awbp;
    private SFGUID ili;
    private final ndk awbq = new jwo(this);

    public jwn(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "NAMECHANGE", 4, null);
        this.awbp = sFGuiDarkfall;
    }

    public final void bky(SFGUID sFGUID) {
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
        hus hus2 = new hus(this.amlx, null, SFPoint.ZERO, SFSize.btwg, hvf2, new hvc(new nly("Name Change")), new kec(this.awbq), new hvd(true), new hva(this.cxe(256)));
        kuc kuc2 = new kuc(this.awbp, SFPoint.ZERO, this.awbq);
        SFSize sFSize = kuc2.ovl();
        sFSize = sFSize.aau(hus2.mpd().aorp.axdw.axud.piq());
        hus2.aak(sFSize);
        hus2.aaz(kuc2);
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.anfk, sFSize);
        hus2.abk(sFPoint);
        return hus2;
    }
}

