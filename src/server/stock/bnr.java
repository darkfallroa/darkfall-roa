// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public abstract class bnr
extends dlm {
    public final cna cHr;
    private final hcz cHs = new enp(this);
    private boolean Initialized;

    public bnr(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, lxi lxi2, cna cna2, kdi[] kdiArray) {
        super(hnf2, string, sFPoint, sFSize, lxi2, kdiArray);
        this.cHr = cna2;
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.k(true);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.k(false);
        super.B();
        this.Initialized = false;
    }

    private void k(boolean bl2) {
        this.cHr.gO().a(bl2, this.cHs);
    }
}

