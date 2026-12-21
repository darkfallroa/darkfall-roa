// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nrk
extends nri {
    private long bvdy;

    public nrk(nrl nrl2, long l) {
        super(nrl2);
        assert (l >= nrl2.bvjf);
        assert (l <= nrl2.bvjg);
        this.bvdy = l;
    }

    public nrk() {
        this(nrl.bvjj);
    }

    public nrk(long l) {
        this(nrl.bvjj, l);
    }

    public nrk(nrl nrl2) {
        this(nrl2, nrl2.ach(0L));
    }

    public nrk(nrk nrk2) {
        this(nrk2.sty(), nrk2.bvdy);
    }

    public final nrl sty() {
        return (nrl)this.sqv();
    }

    @Override
    protected final long stv() {
        return this.bvdy;
    }

    @Override
    protected final void acf(long l) {
        this.bvdy = l;
    }
}

