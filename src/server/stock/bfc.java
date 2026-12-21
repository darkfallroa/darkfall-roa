// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class bfc
extends hkk {
    public final lqt com;
    private final hcz amO = new cjq(this);
    private boolean Initialized;

    public bfc(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, hkf hkf2, lqt lqt2, String string2) {
        super(hnf2, string, sFPoint, sFSize, hkf2, string2);
        this.com = lqt2;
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
    protected void eK() {
        boolean bl2 = this.eD();
        bl2 = !bl2;
        this.com.pi(bl2);
    }

    protected void refresh() {
        this.p(this.com.getValue());
    }

    private void d(boolean bl2) {
        this.com.gO().a(bl2, this.amO);
    }
}

