// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iza
extends hka {
    public final bnf dSr;
    private final hcz amO = new xj(this);
    private boolean Initialized;

    public iza(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, gyk gyk2, bnf bnf2, boolean bl2, int n2, double d2) {
        super(hnf2, string, sFPoint, sFSize, gyk2, bnf2.SX().dzY, bnf2.SX().dzZ, bl2, bnf2.getValue(), d2, null);
        assert (kax.Gm(n2));
        this.dSr = bnf2;
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.d(true);
        this.refresh();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void lW() {
        super.lW();
        this.dSr.N(this.aci());
    }

    protected void refresh() {
        this.aP(this.dSr.getValue());
    }

    private void d(boolean bl2) {
        this.dSr.gO().a(bl2, this.amO);
    }
}

