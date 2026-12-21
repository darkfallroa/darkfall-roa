// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gtq
extends bwk {
    private long hFI;

    public gtq(cf cf2, long l2) {
        super(cf2);
        assert (l2 >= cf2.iIx);
        assert (l2 <= cf2.iIy);
        this.hFI = l2;
    }

    public gtq() {
        this(cf.dk);
    }

    public gtq(long l2) {
        this(cf.dk, l2);
    }

    public gtq(cf cf2) {
        this(cf2, cf2.u(0L));
    }

    public gtq(gtq gtq2) {
        this(gtq2.bjs(), gtq2.hFI);
    }

    public final cf bjs() {
        return (cf)this.bLE();
    }

    @Override
    protected final long HN() {
        return this.hFI;
    }

    @Override
    protected final void f(long l2) {
        this.hFI = l2;
    }
}

