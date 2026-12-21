// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nrc
extends nra {
    private int Value;

    public nrc(nrd nrd2, int n) {
        super(nrd2);
        assert (n >= nrd2.bvio);
        assert (n <= nrd2.bvip);
        this.Value = n;
    }

    public nrc() {
        this(nrd.bvit);
    }

    public nrc(int n) {
        this(nrd.bvit, n);
    }

    public nrc(nrd nrd2) {
        this(nrd2, nrd2.eal(0));
    }

    public nrc(nrc nrc2) {
        this(nrc2.stp(), nrc2.Value);
    }

    public final nrd stp() {
        return (nrd)this.sqv();
    }

    @Override
    protected final int stm() {
        return this.Value;
    }

    @Override
    protected final void eai(int n) {
        this.Value = n;
    }
}

