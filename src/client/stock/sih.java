// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class sih
extends hpd {
    public static final int cvxm = 850;
    public static final int cvxn = 610;
    public static final int cvxo = 2210;

    public sih(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "ADMIN_RACE_ALLIANCES", 204, null);
    }

    @Override
    protected void bax(boolean bl) {
        if (bl && (SFDarkfallConfig.dep == null || !SFDarkfallConfig.dep.isAdmin())) {
            nhv.aav(4, "SFFactoryOfWindowForAdminRaceAlliances", "refused: not an admin");
            return;
        }
        super.bax(bl);
    }

    @Override
    protected hus mfr() {
        SFSize sFSize = new SFSize(850, 610);
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.ange, sFSize);
        hus hus2 = new hus(this.amlx, null, sFPoint, sFSize, this.amlx.anpi, new ked(new SFSize(850, 610), new SFSize(850, 2210)), new hvc(nfb.cxpw), new kec(new sii(this)), new hvd(true), new hva(this.cxe(256)));
        hus2.aaz(new jbj(this.amlx, null, hus2.pcy()));
        return hus2;
    }
}

