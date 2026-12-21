// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class ivp
extends bd {
    protected final an jjc;

    public ivp(dsu dsu2, bnf bnf2, an an2) {
        super(dsu2, bnf2);
        this.jjc = an2;
    }

    public final boolean bKL() {
        return this.af();
    }

    public final void b(boolean bl2, eqi eqi2) {
        this.a(bl2, eqi2);
    }

    @Override
    protected void a(double d2) {
        assert (this.isConstructed());
        this.a(d2, this.jjc);
    }

    protected void a(double d2, an an2) {
        assert (this.isConstructed());
        assert (kax.bD(d2));
        assert (kax.bz(an2));
    }

    protected void a(boolean bl2, eqi eqi2) {
        assert (this.isConstructed());
        assert (kax.nt(bl2));
        assert (kax.bz(eqi2));
    }
}

