// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDirection1D;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kzw
extends gru {
    private final khr kRD;
    private final cvv kRE;
    private boolean Initialized;

    public kzw(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, khr khr2, boolean bl2, boolean bl3, boolean bl4, boolean bl5, hcz hcz2, String string2) {
        super(hnf2, string, sFPoint, sFSize, khr2.aLF, bl2, bl3, bl4, bl5, hcz2, string2);
        this.kRD = khr2;
        this.kRE = new cvv(hnf2, (String)null, this.kRD.aLF.end.Rc, this.cjn(), this.kRD.Tq);
        this.c(this.kRE);
    }

    public final void a(hfa hfa2) {
        assert (hfa2 != null);
        assert (!this.Initialized);
        assert (this.kRE.akR().bPe().aHQ() == null);
        this.kRE.akR().bPe().a(hfa2);
    }

    public final void cjl() {
        SFSize sFSize = this.kRE.getSize();
        this.kRE.akS();
        SFSize sFSize2 = this.kRE.getSize();
        SFSize sFSize3 = this.getSize().h(sFSize2).i(sFSize);
        this.e(sFSize3);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        assert (this.kRE.akR().bPe().aHQ() != null);
        this.Initialized = true;
        super.A();
        this.d(true);
        this.oZ();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void cL() {
        assert (this.Initialized);
        super.cL();
        this.oZ();
    }

    @Override
    protected void c(SFDirection1D sFDirection1D) {
        assert (this.Initialized);
        assert (sFDirection1D == SFDirection1D.BACKWARD || sFDirection1D == SFDirection1D.FORWARD);
        hfa hfa2 = this.cjm();
        lvr lvr2 = this.bpr();
        lvr2 = lvr2 == null ? this.bkZ() : (hfa2.h(lvr2) ? (sFDirection1D == SFDirection1D.FORWARD && lvr2 == hfa2.bpt() ? this.bps() : (sFDirection1D == SFDirection1D.BACKWARD && lvr2 == hfa2.bps() ? this.bpt() : hfa2.a(lvr2, sFDirection1D))) : (sFDirection1D == SFDirection1D.FORWARD && lvr2 == this.bpt() ? hfa2.bps() : (sFDirection1D == SFDirection1D.BACKWARD && lvr2 == this.bps() ? hfa2.bpt() : this.a(lvr2, sFDirection1D))));
        this.b(lvr2);
    }

    @Override
    protected lvr bkZ() {
        return this.cjm().bkZ();
    }

    @Override
    protected boolean a(lvr lvr2) {
        assert (this.h(lvr2));
        if (super.a(lvr2)) {
            return true;
        }
        return lvr2 == this.kRE;
    }

    private hfa cjm() {
        return (hfa)this.kRE.akR().bPe().aHQ();
    }

    private void oZ() {
        this.kRE.e(this.cjn());
    }

    private SFSize cjn() {
        int n2 = this.getWidth() - this.kRD.aLF.end.Rc.X * 2;
        int n3 = this.getHeight() - this.kRD.aLF.end.Rc.Y - this.bkY();
        return new SFSize(n2, n3);
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

