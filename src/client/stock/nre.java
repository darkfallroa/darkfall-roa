// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nre
extends nra {
    private final nps bviu;
    private final int bviv;

    public nre(nrf nrf2, nps nps2, int n) {
        super(nrf2);
        this.bviu = nps2;
        this.bviv = n;
    }

    public nre(nre nre2) {
        this(nre2.str(), nre2.bviu, nre2.bviv);
    }

    public nrf str() {
        return (nrf)this.sqv();
    }

    @Override
    protected final int stm() {
        return this.bviu.eac(this.bviv);
    }

    @Override
    protected final void eai(int n) {
        this.bviu.akc(this.bviv, n);
    }
}

