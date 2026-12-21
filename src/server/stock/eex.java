// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public abstract class eex
extends eqn {
    protected final SFSize bus;
    protected final fkr fhw;
    private final hcz fhx = new jp(this);
    private final hcz fhy = new jo(this);
    private final hcz fhz = new kc(this);
    private final hcz fhA = new kd(this);
    private final hcz fhB = new ka(this);
    public final hcz cQu = new kb(this);
    private eis fhC;

    public eex(bcs bcs2, String string, String string2, SFSize sFSize, fkr fkr2, boolean bl2, boolean bl3, boolean bl4, boolean bl5, cef cef2) {
        super(bcs2, string, string2, 4 | (bl2 ? 1 : 0) | (bl3 ? 2 : 0) | (bl4 ? 64 : 0) | (bl5 ? 128 : 272), cef2);
        this.bus = sFSize;
        this.fhw = fkr2;
    }

    public eis aBg() {
        return this.fhC;
    }

    public void b(eis eis2) {
        if (this.fhC != null) {
            if (this.fhC.isActive()) {
                this.fhC.aDw();
                if (this.aGQ()) {
                    this.aGT();
                }
            }
            this.aD(false);
        }
        this.fhC = eis2;
        if (this.fhC != null) {
            this.aD(true);
            if (this.fhC.isActive()) {
                this.aGS();
            }
        }
    }

    @Override
    protected egc jT() {
        assert (this.fhC != null);
        assert (this.fhC != this.Ud.cN().aHM.axi());
        assert (this.fhC != this.Ud.cN().aHN.kNX);
        eio eio2 = this.SZ();
        SFPoint sFPoint = eex.b(this.Ud, this.bus);
        SFSize sFSize = this.bus.h(this.fhw.ggb.iWk.Tl.bIy());
        egc egc2 = new egc(this.Ud, (String)null, sFPoint, sFSize, this.fhw, new kfn(this.fhC.aDl()), new coz(this.cQu), new pi(true), new kwl(this.hasAttribute(256)));
        egc2.y(eio2);
        return egc2;
    }

    @Override
    protected void aC(boolean bl2) {
        if (bl2) {
            if (this.fhC != null && !this.fhC.isActive()) {
                this.fhC.aDv();
                return;
            }
        } else if (this.fhC != null && this.fhC.isActive()) {
            this.fhC.aDw();
            return;
        }
        super.aC(bl2);
    }

    @Override
    protected void ah() {
        super.ah();
        if (this.fhC != null) {
            this.aD(false);
        }
    }

    @Override
    protected void aBh() {
        if (this.fhC != null) {
            this.fhC.aDv();
        }
    }

    protected abstract eio SZ();

    protected void aBi() {
        this.b(null);
    }

    protected void aBj() {
        if (this.aGQ()) {
            hbe hbe2 = this.fhC.aDl();
            this.aGP().e(hbe2);
        }
    }

    private static final SFPoint b(bcs bcs2, SFSize sFSize) {
        SFRectangle sFRectangle = new SFRectangle(SFPoint.ZERO, bcs2.iqK.getSize());
        sFRectangle = sFRectangle.newExpanded(-(sFRectangle.W / 3), -(sFRectangle.H / 3));
        SFPoint sFPoint = sFRectangle.newRandomPoint(bcs2.cN().aHG);
        return new SFPoint(sFPoint.X - sFSize.W / 2, sFPoint.Y - sFSize.H / 2);
    }

    private String aBk() {
        return null;
    }

    private void aD(boolean bl2) {
        this.fhC.aDo().a(bl2, this.fhx);
        this.fhC.aDp().a(bl2, this.fhy);
        this.fhC.aDq().a(bl2, this.fhz);
        this.fhC.aDt().a(bl2, this.fhA);
        this.fhC.aDu().a(bl2, this.fhB);
    }

    static /* synthetic */ eis a(eex eex2) {
        return eex2.fhC;
    }
}

