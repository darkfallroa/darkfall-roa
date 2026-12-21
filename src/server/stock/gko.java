// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gko
extends hoh {
    private boolean Initialized;

    public gko(hnf hnf2, String string) {
        super(hnf2, string, hnf2.iqK.getSize(), false);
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
    protected boolean e(int n2, int n3) {
        return false;
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

