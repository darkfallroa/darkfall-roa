// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class bcn
extends ids {
    private final dck bxS;
    private final bhz bxT;
    private final bhz bxU;
    private final bhz bxV;
    private final ss bxW;
    private final hcz bxX = new epb(this);
    private boolean Initialized;

    public bcn(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize) {
        super(bcs2, string, sFPoint, sFSize, bcs2.bzh);
        this.bxT = new bhz(bcs2, null, this.b(bcs2.byg.ken, bcs2.byg.kcS), bcs2.byg.kcS, this.cM().byk, 0.0f, 10.0f, 5.0f, eab.eUp);
        this.c(this.bxT);
        this.bxU = new bhz(bcs2, null, this.b(bcs2.byg.keo, bcs2.byg.kcS), bcs2.byg.kcS, this.cM().byl, 0.0f, 10.0f, 5.0f, eab.eUq);
        this.c(this.bxU);
        this.bxV = new bhz(bcs2, null, this.b(bcs2.byg.kep, bcs2.byg.kcS), bcs2.byg.kcS, this.cM().bym, 0.0f, 10.0f, 5.0f, eab.eUr);
        this.c(this.bxV);
        this.bxW = new ss(bcs2, null, this.b(bcs2.byg.keq, bcs2.byg.kcS), bcs2.byg.kcS, this.cM().byp, eab.eUs);
        this.bxW.K(-100.0f, 10.0f);
        this.c(this.bxW);
        this.bxS = new dck(this.fvt, null, bcs2.byg.kel, bcs2.byg.kem, this.cM().kDk, "");
        this.c(this.bxS);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.d(true);
        this.Initialized = true;
        this.IQ();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected gdn eF() {
        assert (this.Initialized);
        return this.fvt.iqD;
    }

    @Override
    protected void G() {
        assert (this.Initialized);
        this.IR().aBZ();
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    protected final amh cN() {
        return this.cM().cN();
    }

    protected final void IQ() {
        assert (this.Initialized);
        kwk kwk2 = this.cN().aHN;
        this.bxS.D(kwk2.rx());
        this.bxT.K(0.0f, kwk2.Fj());
        this.bxT.aP(kwk2.chA());
        this.bxU.K(0.0f, kwk2.chC());
        this.bxU.aP(kwk2.chB());
        this.bxV.K(0.0f, kwk2.chE());
        this.bxV.aP(kwk2.chD());
        this.bxW.aP(izc.w(kwk2.chF(), -100, 10));
        this.bxW.X(kwk2.chG());
    }

    private egc IR() {
        return (egc)this.aFV();
    }

    private SFPoint b(SFPoint sFPoint, SFSize sFSize) {
        return new SFPoint(sFPoint.X - sFSize.W / 2, sFPoint.Y - sFSize.H / 2);
    }

    private void d(boolean bl2) {
        this.cN().aHN.chx().a(bl2, this.bxX);
    }

    static /* synthetic */ boolean a(bcn bcn2) {
        return bcn2.Initialized;
    }
}

