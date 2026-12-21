// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nrx
extends nrt {
    public final nps bvkf;
    public final int bvkg;

    public nrx(nry nry2, nps nps2, int n) {
        super(nry2);
        this.bvkf = nps2;
        this.bvkg = n;
    }

    public nrx(nrx nrx2) {
        this(nrx2.suj(), nrx2.bvkf, nrx2.bvkg);
    }

    public final nry suj() {
        return (nry)this.sqv();
    }

    @Override
    protected final String sug() {
        return (String)this.bvkf.eaa(this.bvkg);
    }

    @Override
    protected final void bud(String string) {
        this.bvkf.aak(this.bvkg, string);
    }
}

