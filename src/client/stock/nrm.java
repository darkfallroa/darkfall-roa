// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nrm
extends nri {
    private final nps bvjk;
    private final int bvjl;

    public nrm(nrn nrn2, nps nps2, int n) {
        super(nrn2);
        this.bvjk = nps2;
        this.bvjl = n;
    }

    public nrm(nrm nrm2) {
        this(nrm2.sua(), nrm2.bvjk, nrm2.bvjl);
    }

    public nrn sua() {
        return (nrn)this.sqv();
    }

    @Override
    protected final long stv() {
        return this.bvjk.eae(this.bvjl);
    }

    @Override
    protected final void acf(long l) {
        this.bvjk.aae(this.bvjl, l);
    }
}

