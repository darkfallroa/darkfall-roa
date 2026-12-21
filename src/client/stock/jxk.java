// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jxk
extends hpd {
    public final SFGuiDarkfall awda;
    public final jqg awdb;
    private boolean awdc = false;
    private final ndk awdd = new jxl(this);

    public jxk(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "TELEPORTATION", 500, null);
        this.awda = sFGuiDarkfall;
        this.awdb = ((SFGuiManagerDarkfall)this.awda.bcbv).aogy;
    }

    public void dds(int n) {
        if (!this.awdc) {
            this.awdc = true;
            this.awdb.dda(n);
        }
        this.mfp();
    }

    @Override
    protected void bax(boolean bl) {
        if (bl) {
            this.awdc = false;
        } else if (!this.awdc) {
            this.awdc = true;
            this.awdb.dda(-1);
        }
        super.bax(bl);
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.amlx.anoz;
        int n = SFDarkfallConstants.aaa(this.amlx.mfz().aofz.oen());
        hus hus2 = new hus(this.amlx, null, SFPoint.ZERO, SFSize.btwg, hvf2, new hvc(nfb.bqtv.aad(new nls(n))), new kec(this.awdd), new hvd(true), new hva(this.cxe(256)));
        iyq iyq2 = new iyq(this.awda, null);
        hus2.aaz(iyq2);
        SFSize sFSize = iyq2.ovl();
        sFSize = sFSize.aau(hus2.mpd().aorp.axdw.axud.piq());
        hus2.aak(sFSize);
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.angh, sFSize);
        hus2.abk(sFPoint);
        return hus2;
    }
}

