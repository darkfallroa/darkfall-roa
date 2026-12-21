// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;

public class bzo
extends ids {
    private final att dqZ;
    private final bhz dra;
    private final hcz drb = new grj(this);
    private boolean Initialized;
    private final avf drc;

    public bzo(bcs bcs2, String string, SFPoint sFPoint, avf avf2) {
        super(bcs2, string, sFPoint, bcs2.bzk.cOD.ang, bcs2.bzk);
        this.drc = avf2;
        this.dqZ = new att(this.fvt, (String)null, bcs2.byg.khW, bcs2.byg.khX, lzk.lEn);
        this.dra = new bhz(bcs2, null, bcs2.byg.kia, bcs2.byg.kcS, this.cM().byk, 0.0f, 10.0f, 5.0f, eab.eUp);
        this.c(this.dra);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.d(true);
        this.aFV().c(this.dqZ);
        this.Initialized = true;
        this.update();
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

    private void update() {
        this.dqZ.b(this.drc.Fg());
        this.dqZ.b(this.drc.Fg());
        this.dra.K(0.0f, this.drc.Fj());
        this.dra.aP(this.drc.Fi());
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    private egc IR() {
        return (egc)this.aFV();
    }

    private void d(boolean bl2) {
        this.drc.gO().a(bl2, this.drb);
    }

    static /* synthetic */ boolean a(bzo bzo2) {
        return bzo2.Initialized;
    }

    static /* synthetic */ void b(bzo bzo2) {
        bzo2.update();
    }
}

