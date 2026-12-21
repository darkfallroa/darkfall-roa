// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class efn
extends py {
    public final iqv fiE;
    private final hcz amO = new hcq(this);
    private boolean Initialized;

    public efn(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, iio iio2, iqv iqv2, int n2, float f2) {
        super(hnf2, string, sFPoint, sFSize, iio2, iqv2.bIm().jfY, iqv2.bIm().jfZ, iqv2.getValue(), n2, f2);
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
        this.fiE.ih((float)this.lT().bpd());
    }

    protected void refresh() {
        this.lT().aO(this.fiE.getValue());
    }

    private void d(boolean bl2) {
        this.fiE.gO().a(bl2, this.amO);
    }
}

