// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;
import spenefett.util.SFVector3;

public class jye
extends hpd {
    private final SFGuiDarkfall awez;
    private SFGUID ili;
    private SFVector3 awfa;
    private final ndk awfb = new jyf(this);

    public jye(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "TREASUREMAP", 372, null);
        this.awez = sFGuiDarkfall;
    }

    public final SFGUID osp() {
        return this.ili;
    }

    public final void aan(SFGUID sFGUID, SFVector3 sFVector3) {
        this.ili = sFGUID;
        this.awfa = sFVector3;
    }

    @Override
    protected void bax(boolean bl) {
        super.bax(bl);
        if (!bl) {
            this.ili = null;
            this.awfa = null;
        }
    }

    @Override
    protected hus mfr() {
        assert (this.ili != null);
        assert (this.awfa != null);
        hvf hvf2 = this.amlx.anoz;
        hus hus2 = new hus(this.amlx, null, SFPoint.ZERO, SFSize.btwg, hvf2, new hvc(nfb.bqtw), new kec(this.awfb), new hvd(true), new hva(this.cxe(256)));
        kyy kyy2 = new kyy(this.awez, SFPoint.ZERO);
        SFSize sFSize = kyy2.ovl();
        sFSize = sFSize.aau(hus2.mpd().aorp.axdw.axud.piq());
        hus2.aak(sFSize);
        hus2.aaz(kyy2);
        kyy2.ahz(this.awfa);
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.angi, sFSize);
        hus2.abk(sFPoint);
        return hus2;
    }
}

