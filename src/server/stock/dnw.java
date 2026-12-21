// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dnw
extends zo {
    private boolean Initialized;

    public dnw(kns kns2, String string, boolean bl2) {
        super((hnf)kns2, string, kns2.iqK.getSize(), bl2);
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
    }
}

