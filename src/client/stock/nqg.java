// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nqg
extends nqc {
    private nps bvgh;
    private final int bvgy;

    public nqg(nqh nqh2, nps nps2, int n) {
        super(nqh2);
        this.bvgh = nps2;
        this.bvgy = n;
    }

    public nqg(nqg nqg2) {
        this(nqg2.ssq(), nqg2.bvgh, nqg2.bvgy);
    }

    public nqh ssq() {
        return (nqh)this.sqv();
    }

    @Override
    protected final double ssn() {
        return this.bvgh.eaf(this.bvgy);
    }

    @Override
    protected final void ajl(double d) {
        this.bvgh.aaf(this.bvgy, d);
    }
}

