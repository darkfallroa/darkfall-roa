// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qsi
extends hpd {
    private static final SFSize chkn = new SFSize(340, 460);
    private static final SFPoint chko = new SFPoint(320, 160);
    private final SFGuiDarkfall chkp;
    private qsg chkq;
    private final ndk chkr = new qsj(this);

    public qsi(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "ROA_NEARBY_PLAYERS", 68, null);
        this.chkp = sFGuiDarkfall;
    }

    @Override
    protected hus mfr() {
        SFSize sFSize = this.chkp.anoz.aorp.axdw.axud.piq();
        SFSize sFSize2 = chkn.aau(sFSize);
        SFPoint sFPoint = this.amlx.aae(chko, sFSize2);
        hus hus2 = new hus(this.chkp, null, sFPoint, sFSize2, this.chkp.anoz, new hvc(new nly("Nearby Players")), new kec(this.chkr), new hvd(false), new hva(false));
        this.chkq = new qsg(this.chkp, "Nearby Players Panel", chkn);
        hus2.aaz(this.chkq);
        return hus2;
    }

    @Override
    protected void bax(boolean bl) {
        super.bax(bl);
        if (!bl) {
            this.chkq = null;
        }
    }

    public void aab(qrx[] qrxArray, int n) {
        if (!this.mfm()) {
            this.mfo();
        }
        if (this.chkq != null) {
            this.chkq.aaa(qrxArray, n);
        }
    }
}

