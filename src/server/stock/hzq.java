// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;

public class hzq
extends hcl {
    private boolean Initialized;

    public hzq(hnf hnf2, String string, SFPoint sFPoint, fog fog2, String string2, String string3, ljj[] ljjArray, String string4, boolean bl2, Object object, ljj ljj2, ljj ljj3, hcz hcz2, int n2) {
        super(hnf2, string, sFPoint, fog2, string2, string3, ljjArray, string4, bl2, object, ljj2, ljj3, hcz2, n2);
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
        assert (this.Initialized);
        this.bzQ().aBZ();
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    protected final egc bzQ() {
        return (egc)this.aFV();
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

