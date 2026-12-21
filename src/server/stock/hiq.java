// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;
import spenefett.util.SFVector2;

public abstract class hiq
extends esa {
    public final bub ilu;
    private final hcz ilv = new hyy(this);
    private boolean Initialized;
    private SFVector2 ilw;
    private float Scale;

    public hiq(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, bub bub2) {
        super(bcs2, string, sFPoint, sFSize, false);
        this.ilu = bub2;
        this.a(this.ilu);
    }

    public final void a(SFVector2 sFVector2, SFPoint sFPoint) {
        SFPoint sFPoint2 = this.ilu.b(sFVector2);
        this.a(sFPoint2, sFPoint);
    }

    public final boolean dk(float f2) {
        if (koz.E(f2, this.Scale)) {
            return false;
        }
        this.Scale = f2;
        this.Lb();
        return true;
    }

    public final void b(iey iey2) {
        this.ilu.a(iey2);
    }

    public final void a(float f2, iey iey2, SFPoint sFPoint) {
        this.ilu.dD(false);
        SFVector2 sFVector2 = sFPoint == null ? null : this.B(sFPoint);
        this.dk(f2);
        this.b(iey2);
        if (sFPoint != null) {
            this.a(sFVector2, sFPoint);
        }
        this.ilu.dD(true);
    }

    public final SFVector2 B(SFPoint sFPoint) {
        SFPoint sFPoint2 = this.A(sFPoint);
        SFVector2 sFVector2 = this.ilu.g(sFPoint2);
        return sFVector2;
    }

    public final SFPoint e(SFVector2 sFVector2) {
        SFPoint sFPoint = this.ilu.b(sFVector2);
        SFPoint sFPoint2 = this.z(sFPoint);
        return sFPoint2;
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.d(true);
        this.Initialized = true;
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void G() {
        assert (this.Initialized);
        super.G();
        if (this.a(this.aFW(), eqi.class) == this.ilu && this.Lc()) {
            this.bqH();
        }
    }

    @Override
    protected void cI() {
        assert (this.Initialized);
        super.cI();
        if (this.bqG()) {
            this.bqI();
        }
    }

    @Override
    protected void cJ() {
        assert (this.Initialized);
        super.cJ();
        if (this.bqG()) {
            this.bqJ();
        }
    }

    @Override
    protected void eG() {
        assert (this.Initialized);
        super.eG();
        if (this.bqG()) {
            this.bqJ();
        }
    }

    @Override
    protected gdn eF() {
        assert (this.Initialized);
        if (this.Lc()) {
            return this.fvt.iqD;
        }
        return super.eF();
    }

    protected boolean Lc() {
        return false;
    }

    protected void KZ() {
        assert (this.Initialized);
        this.ilu.Wu();
    }

    protected void La() {
        assert (this.Initialized);
        this.ilu.Wv();
    }

    protected void Lb() {
        this.ilu.dk(this.Scale);
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    protected final amh cN() {
        return this.cM().cN();
    }

    private boolean bqG() {
        return this.ilw != null;
    }

    private void bqH() {
        assert (!this.bqG());
        this.aGy();
        this.ilw = this.B(this.aFW());
        assert (this.bqG());
    }

    private void bqI() {
        assert (this.bqG());
        this.a(this.ilw, this.aFW());
        assert (this.bqG());
    }

    private void bqJ() {
        assert (this.bqG());
        this.ilw = null;
        if (this.aGA()) {
            this.aGz();
        }
        assert (!this.bqG());
    }

    protected final void f(SFVector2 sFVector2) {
        SFPoint sFPoint = this.ilu.b(sFVector2);
        int n2 = sFPoint.X - this.getWidth() / 2;
        int n3 = sFPoint.Y - this.getHeight() / 2;
        this.ilu.aI(-n2, -n3);
    }

    private void d(boolean bl2) {
        this.cN().aHN.chy().a(bl2, this.ilv);
    }

    static /* synthetic */ boolean a(hiq hiq2) {
        return hiq2.Initialized;
    }
}

