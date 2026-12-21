// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jrz
extends hpd {
    public static final int cvxq = 520;
    public static final int cvxr = 610;
    public static final int cvxs = 2210;

    public jrz(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "ADMIN_ITEMS", 204, lll.bddq);
    }

    @Override
    protected void bax(boolean bl) {
        if (bl && (SFDarkfallConfig.dep == null || !SFDarkfallConfig.dep.isAdmin())) {
            nhv.aav(4, "SFFactoryOfWindowForAdminResourceList", "refused: not an admin");
            return;
        }
        super.bax(bl);
    }

    @Override
    protected hus mfr() {
        SFSize sFSize = new SFSize(520, 610);
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.ange, sFSize);
        hus hus2 = new hus(this.amlx, null, sFPoint, sFSize, this.amlx.anpi, new ked(new SFSize(520, 610), new SFSize(520, 2210)), new hvc(nfb.cxpv), new kec(new jsa(this)), new hvd(true), new hva(this.cxe(256)));
        hus2.aaz(new hzl(this.amlx, null, SFPoint.ZERO, hus2.pcy()));
        return hus2;
    }
}

