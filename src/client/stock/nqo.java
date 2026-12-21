// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nqo
extends nqk {
    private final nps bvhn;
    private final int bvho;

    public nqo(nqp nqp2, nps nps2, int n) {
        super(nqp2);
        this.bvhn = nps2;
        this.bvho = n;
    }

    public nqo(nqo nqo2) {
        this(nqo2.ssy(), nqo2.bvhn, nqo2.bvho);
    }

    public nqp ssy() {
        return (nqp)this.sqv();
    }

    @Override
    protected final ndw ssu() {
        return (ndw)this.bvhn.eaa(this.bvho);
    }

    @Override
    protected final void aab(ndw ndw2) {
        this.bvhn.aak(this.bvho, ndw2);
    }
}

