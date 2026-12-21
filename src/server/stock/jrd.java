// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class jrd
extends lvr {
    private final kkb lg;
    private final gcs jOu;
    private boolean Initialized;
    private eqi jOv;

    public jrd(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, gcs gcs2) {
        super(hnf2, string, sFPoint, sFSize, gcs2.cvK);
        this.jOu = gcs2;
        this.lg = new kkb(hnf2, null, SFPoint.ZERO, sFSize, this.jOu.Tl);
        this.c(this.lg);
    }

    public final eqi bTL() {
        return this.jOv;
    }

    public final void y(eqi eqi2) {
        this.jOv = eqi2;
        this.c(this.jOv);
        this.i(this.jOv);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.k(true);
        this.Initialized = true;
        this.bjt();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.k(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void cL() {
        assert (this.Initialized);
        super.cL();
        this.bjt();
    }

    protected SFRectangle getClientRect() {
        int n2 = this.jOu.Tl.bIu();
        int n3 = this.jOu.Tl.bIv();
        int n4 = this.jOu.Tl.bIw();
        int n5 = this.jOu.Tl.bIx();
        return new SFRectangle(n2, n3, Math.max(0, this.getWidth() - (n2 + n4)), Math.max(0, this.getHeight() - (n3 + n5)));
    }

    private void bjt() {
        SFRectangle sFRectangle = this.Se();
        this.lg.j(sFRectangle);
        sFRectangle = this.getClientRect();
        sFRectangle = this.lg.a((eqi)this, sFRectangle);
        this.jOv.j(sFRectangle);
    }

    private void k(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

