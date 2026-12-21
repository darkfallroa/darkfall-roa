// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jsk
extends hpd {
    private final SFGuiDarkfall avub;
    private SFGUID ili;
    private final ndk avuc = new jsl(this);

    public jsk(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "TITLES", 4, null);
        this.avub = sFGuiDarkfall;
    }

    public final void bkv(SFGUID sFGUID) {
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
        hus hus2 = new hus(this.amlx, null, SFPoint.ZERO, SFSize.btwg, hvf2, new hvc(new nly("Character Options")), new kec(this.avuc), new hvd(true), new hva(this.cxe(256)));
        kle kle2 = new kle(this.avub, null, SFPoint.ZERO, new SFSize(300, 400));
        SFSize sFSize = kle2.ovl();
        sFSize = sFSize.aau(hus2.mpd().aorp.axdw.axud.piq());
        hus2.aak(sFSize.aau(new SFSize(0, 32)));
        hus2.aaz(kle2);
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.anfk, sFSize);
        hus2.abk(sFPoint);
        return hus2;
    }
}

