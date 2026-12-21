// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCitybuilding$SESSIONSTATE;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class iet
extends eqn {
    private final hcz cQu = new bjb(this);
    private final hcz fju = new biy(this);
    private final hcz iNo = new bix(this);

    public iet(bcs bcs2) {
        super(bcs2, null, "CITYBUILDING", 12, null);
        this.bCl();
        this.d(true);
    }

    @Override
    protected egc jT() {
        fkr fkr2 = this.Ud.byJ;
        SFSize sFSize = this.Ud.byg.kgN;
        SFPoint sFPoint = this.Ud.e(this.Ud.byg.kgM, sFSize);
        egc egc2 = new egc(this.Ud, (String)null, sFPoint, sFSize, fkr2, new et(this.Ud.byg.kgP, this.Ud.byg.kgO), new kfn(eab.eUR), new coz(this.cQu), new pi(true), new kwl(this.hasAttribute(256)));
        switch (this.Ud.cN().aHU.bUU()) {
            case INACTIVE: {
                assert (false);
                break;
            }
            case CATEGORIES: {
                xc xc2 = new xc(this.Ud, (String)null, SFPoint.ZERO, SFSize.llm, this.cQu);
                egc2.y(xc2);
                break;
            }
            case ITEMS: {
                hyx hyx2 = new hyx(this.Ud, (String)null, SFPoint.ZERO, SFSize.llm, this.cQu);
                egc2.y(hyx2);
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        return egc2;
    }

    @Override
    protected void ah() {
        this.d(false);
        super.ah();
    }

    private void bCl() {
        this.hA(false);
        SFManagerForCitybuilding$SESSIONSTATE sFManagerForCitybuilding$SESSIONSTATE = this.Ud.cN().aHU.bUU();
        if (sFManagerForCitybuilding$SESSIONSTATE != SFManagerForCitybuilding$SESSIONSTATE.INACTIVE) {
            this.aGS();
        }
    }

    private amh cN() {
        return this.Ud.cN();
    }

    private void d(boolean bl2) {
        this.Ud.IW().a(bl2, this.fju);
        this.cN().aHU.bUR().a(bl2, this.iNo);
    }

    static /* synthetic */ amh a(iet iet2) {
        return iet2.cN();
    }

    static /* synthetic */ bcs b(iet iet2) {
        return iet2.Ud;
    }

    static /* synthetic */ void c(iet iet2) {
        iet2.bCl();
    }
}

