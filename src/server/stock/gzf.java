// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class gzf
extends bjg {
    private final cwc hPl;
    private final kcd hPm;
    protected final aug hPn;
    private final hcz hPo = new ayx(this);
    private final kii hPp = new ayq(this);
    private final kii hPq = new ays(this);
    private boolean Initialized;

    public gzf(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, cwc cwc2, aug aug2) {
        super(hnf2, string, sFPoint, sFSize, new SFSize(3, 3), new SFPoint(1, 1));
        assert (cwc2 != null);
        assert (!aug2.isInitialized());
        this.hPl = cwc2;
        this.hPn = aug2;
        this.a(SFDimension.HORIZONTAL, 0, this.hPl.eex.W);
        this.a(SFDimension.HORIZONTAL, 2, this.hPl.eex.W);
        this.a(SFDimension.VERTICAL, 0, this.hPn.getHeight());
        this.a(SFDimension.VERTICAL, 2, this.hPl.eex.H);
        att att2 = new att(hnf2, (String)null, SFPoint.ZERO, SFSize.llm, this.hPl.eey);
        this.b(0, 0, att2);
        this.hPm = new kcd(hnf2, null, SFPoint.ZERO, SFSize.llm, this.hPl.eew);
        this.b(0, 1, this.hPm);
        this.hPn.x(SFPoint.ZERO);
        this.hPm.bPe().a(this.hPn);
        att att3 = new att(hnf2, (String)null, SFPoint.ZERO, SFSize.llm, this.hPl.eeA);
        this.b(0, 2, att3);
        att att4 = new att(hnf2, (String)null, SFPoint.ZERO, SFSize.llm, this.hPl.eeB);
        this.b(1, 0, att4);
        this.b(1, 1, this.bmB());
        att att5 = new att(hnf2, (String)null, SFPoint.ZERO, SFSize.llm, this.hPl.eeC);
        this.b(1, 2, att5);
        att att6 = new att(hnf2, (String)null, SFPoint.ZERO, SFSize.llm, this.hPl.eeD);
        this.b(2, 0, att6);
        att att7 = new att(hnf2, (String)null, SFPoint.ZERO, SFSize.llm, this.hPl.eeE);
        this.b(2, 1, att7);
        att att8 = new att(hnf2, (String)null, SFPoint.ZERO, SFSize.llm, this.hPl.eeF);
        this.b(2, 2, att8);
    }

    public void b(evu evu2) {
        assert (evu2 != null);
        this.hPn.b(evu2);
    }

    public evu Ey() {
        return this.hPn.Ey();
    }

    public void a(evu evu2, int n2) {
        this.hPn.a(evu2, n2);
    }

    public void c(evu evu2) {
        assert (evu2 != null);
        this.hPn.c(evu2);
    }

    public eqi bmy() {
        assert (this.Initialized);
        return this.O(1, 1);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.d(true);
        this.bmA();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    protected void bmz() {
        this.bmA();
    }

    private void bmA() {
        evu evu2 = this.hPn.Ey();
        SFPoint sFPoint = this.Q(1, 1);
        SFSize sFSize = this.P(1, 1);
        eqi eqi2 = evu2 == null ? this.bmB() : evu2.a(sFPoint, sFSize);
        this.c(1, 1, eqi2);
        this.i(eqi2);
        if (this.hPn.Ez()) {
            eqi2.aGt();
        }
    }

    private eqi bmB() {
        att att2 = new att(this.fvt, (String)null, SFPoint.ZERO, SFSize.llm, this.hPl.eeG);
        return att2;
    }

    private void d(boolean bl2) {
        this.hPn.Ew().a(bl2, this.hPo);
        this.a(bl2, this.hPp, 9, SFKeyModifier.SetOfCtrl);
        this.a(bl2, this.hPq, 9, SFKeyModifier.SetOfShiftCtrl);
    }

    static /* synthetic */ boolean a(gzf gzf2) {
        return gzf2.Initialized;
    }
}

