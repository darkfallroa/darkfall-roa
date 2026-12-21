// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFSize;

public class zo
extends hoh
implements ajy {
    private boolean Initialized;

    public zo(hnf hnf2, String string, SFSize sFSize, boolean bl2) {
        super(hnf2, string, sFSize, bl2);
    }

    public final an qG() {
        assert (this.Initialized);
        List list = this.yk();
        for (int i2 = list.size() - 1; i2 > 0; --i2) {
            eqi eqi2 = (eqi)list.get(i2);
            if (!(eqi2 instanceof an) || !eqi2.isInitialized()) continue;
            return (an)eqi2;
        }
        return null;
    }

    public final void a(an an2) {
        assert (this.Initialized);
        assert (an2 != null);
        an2.b(this);
        this.a((eqi)an2, (float)this.fvt.bta());
    }

    @Override
    public final boolean a(eqi eqi2) {
        return this.b(eqi2);
    }

    @Override
    public final void qH() {
        this.qK();
    }

    @Override
    public final void qI() {
        this.qL();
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
        this.Initialized = false;
        super.B();
    }

    @Override
    protected void G() {
        eqi eqi2;
        assert (this.Initialized);
        if (this.ym() instanceof an && (eqi2 = this.a(this.aFW(), an.class)) == null) {
            this.i((eqi)null);
        }
        super.G();
    }

    @Override
    protected void qJ() {
        assert (this.Initialized);
        super.qJ();
        an an2 = this.qG();
        if (an2 != null) {
            this.i(an2);
        }
    }

    protected boolean b(eqi eqi2) {
        assert (this.Initialized);
        assert (eqi2 != null);
        return eqi2 instanceof an;
    }

    protected void qK() {
    }

    protected void qL() {
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

