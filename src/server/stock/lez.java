// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFDimension;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lez
extends bjg {
    private final SFGUID oj;
    private final ids kWu;
    private final att kWv;
    private final att ol;
    private final eio eGd;
    private final ids on;
    private final dck kWw;
    private final dck oo;
    private final dck op;
    private final bua kWx;
    private final hcz kWy = new hqn(this);
    private final hcz kWz = new hqs(this);
    private boolean Initialized;

    public lez(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, SFGUID sFGUID) {
        super(bcs2, string, sFPoint, sFSize, new SFSize(1, 5), new SFPoint(0, 2));
        assert (sFGUID != null);
        this.oj = sFGUID;
        this.a(SFDimension.HORIZONTAL, 0, 350);
        bcs2.byg.getClass();
        this.a(SFDimension.VERTICAL, 0, 40);
        this.a(SFDimension.VERTICAL, 1, 4);
        this.a(SFDimension.VERTICAL, 2, 300);
        this.a(SFDimension.VERTICAL, 3, 4);
        bcs2.byg.getClass();
        this.a(SFDimension.VERTICAL, 4, 40);
        this.kWu = new ids(this.fvt, null, SFPoint.ZERO, SFSize.llm, bcs2.kEy);
        this.b(0, 0, this.kWu);
        String string2 = null;
        SFPoint sFPoint2 = new SFPoint(10, 10);
        bcs2.byg.getClass();
        this.kWw = new dck(this.fvt, string2, sFPoint2, new SFSize(250, 40 - 20), bcs2.kDF, eab.eRZ.h());
        this.kWu.c(this.kWw);
        this.kWv = new att(this.fvt, (String)null, SFPoint.ZERO, SFSize.llm, bcs2.byg.kbl);
        this.b(1, 0, this.kWv);
        this.eGd = new eio(bcs2, null, SFPoint.ZERO, SFSize.llm, bcs2.kEH, this.cN().aHM.axi(), null);
        this.b(2, 0, this.eGd);
        this.i(this.eGd);
        this.ol = new att(this.fvt, (String)null, SFPoint.ZERO, SFSize.llm, bcs2.byg.kbl);
        this.b(3, 0, this.ol);
        this.on = new ids(this.fvt, null, SFPoint.ZERO, SFSize.llm, bcs2.kEy);
        this.b(4, 0, this.on);
        this.oo = new dck(this.fvt, null, new SFPoint(10, 10), new SFSize(148, 32), bcs2.kDk, eab.eSa.h());
        this.on.c(this.oo);
        this.op = new dck(this.fvt, null, new SFPoint(140, 2), new SFSize(66, 32), bcs2.kDJ, eab.eRu.h());
        this.on.c(this.op);
        this.kWx = new bua(this.fvt, null, new SFPoint(338, 4), new SFSize(128, 32), SFControlButton$Mode.Click, bcs2.kDZ, eab.eSb.h());
        this.kWx.eB().a(true, this.kWy);
        this.on.c(this.kWx);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.d(true);
        this.refresh();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        this.Initialized = false;
        super.B();
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    protected final amh cN() {
        return this.cM().cN();
    }

    private float gq() {
        float f2 = 0.0f;
        for (lqj lqj2 : this.cN().aHM.axi().arS()) {
            clk clk2 = (clk)lqj2;
            efr efr2 = clk2.jt(1552);
            if (efr2 == null) continue;
            float f3 = efr2.OX();
            f2 += f3;
        }
        return f2;
    }

    private void ckJ() {
        this.cN().aHN.mu(this.oj);
    }

    private void refresh() {
        float f2 = this.gq();
        kep kep2 = new kep(f2);
        this.op.D(((hbe)kep2).h());
        this.kWx.pv(koz.E(f2, 0.0f));
    }

    private void d(boolean bl2) {
        this.cN().aHM.axi().aDr().a(bl2, this.kWz);
    }

    static /* synthetic */ void a(lez lez2) {
        lez2.ckJ();
    }

    static /* synthetic */ void b(lez lez2) {
        lez2.refresh();
    }
}

