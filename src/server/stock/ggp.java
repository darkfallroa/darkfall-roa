// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ggp
extends hka {
    public final iqv fiE;
    private final hcz amO = new lnl(this);
    private boolean Initialized;

    public ggp(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, gyk gyk2, iqv iqv2, boolean bl2, int n2, double d2) {
        super(hnf2, string, sFPoint, sFSize, gyk2, iqv2.bIm().jfY, iqv2.bIm().jfZ, bl2, iqv2.getValue(), d2, null);
        assert (kax.Gm(n2));
        this.fiE = iqv2;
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
        this.fiE.ih((float)this.aci());
    }

    protected void refresh() {
        this.aP(this.fiE.getValue());
    }

    private void d(boolean bl2) {
        this.fiE.gO().a(bl2, this.amO);
    }
}

