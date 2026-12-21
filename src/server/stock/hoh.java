// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hoh
extends alc {
    public final boolean itf;
    private final hcz itg = new by(this);
    private boolean Initialized;

    public hoh(hnf hnf2, String string, SFSize sFSize, boolean bl2) {
        super(hnf2, string, SFPoint.ZERO, sFSize);
        this.itf = bl2;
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

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
        alc alc2 = this.aFV();
        if (alc2 != null) {
            alc2.aFQ().a(bl2, this.itg);
        }
    }
}

