// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class had
extends gem
implements fzu {
    private boolean Initialized;

    public had(bcs bcs2, String string, evu evu2, fll fll2, boolean bl2, boolean bl3) {
        super((hnf)bcs2, string, evu2, fll2, bl2, bl3);
    }

    @Override
    public void df() {
        assert (this.Initialized);
        assert (this.cM().bAE.acF());
        if (this.eE()) {
            this.eO();
        }
    }

    @Override
    public void dg() {
    }

    @Override
    public boolean a(alc alc2, boolean bl2) {
        assert (kax.nt(bl2));
        if (!(alc2 instanceof azz)) {
            return false;
        }
        azz azz2 = (azz)alc2;
        return azz2.a(this, bl2);
    }

    @Override
    public void dh() {
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.d(true);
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
        super.G();
        if (this.bcs() == null) {
            this.cM().bAE.b(this, this.fvt.bsZ());
        }
    }

    private bcs cM() {
        return (bcs)this.fvt;
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

