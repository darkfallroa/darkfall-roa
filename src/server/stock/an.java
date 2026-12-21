// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class an
extends alc {
    private final iiv bd = new iiv(null);
    private boolean Initialized;
    private SFColorRGBA be = SFColorRGBA.COLORSHIFT_NEUTRAL;

    public an(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize) {
        super(hnf2, string, sFPoint, sFSize);
    }

    public final SFColorRGBA E() {
        return this.be;
    }

    public final boolean a(SFColorRGBA sFColorRGBA) {
        if (sFColorRGBA.equals(this.be)) {
            return false;
        }
        this.be = sFColorRGBA;
        this.L();
        return true;
    }

    public final SFColorRGBA F() {
        return this.bd.getColor();
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        assert (this.aFV() instanceof hoh);
        this.d(true);
        this.L();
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
        if (this.I()) {
            this.aGt();
        }
        super.G();
    }

    @Override
    protected void a(boolean bl2, eqi eqi2, int n2) {
        assert (this.Initialized);
        assert (this.aFV() != this);
        super.a(bl2, eqi2, n2);
        if (eqi2 instanceof ifs) {
            this.bd.a(bl2, (ifs)eqi2);
        }
    }

    @Override
    protected void H() {
        assert (this.Initialized);
        super.H();
        if (!this.Initialized) {
            return;
        }
        if (this.isFocusOwner()) {
            this.aGf();
        }
        this.L();
    }

    protected boolean I() {
        if (this.isFocusOwner()) {
            return false;
        }
        return !this.fvt.btn();
    }

    protected SFColorRGBA J() {
        return this.be;
    }

    protected void K() {
    }

    protected final void L() {
        assert (this.Initialized);
        SFColorRGBA sFColorRGBA = this.J();
        if (!this.bd.T(sFColorRGBA)) {
            return;
        }
        this.K();
    }

    protected final zo M() {
        return (zo)this.aGs();
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

