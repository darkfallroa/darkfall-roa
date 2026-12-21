// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nqe
extends nqc {
    private double glp;

    public nqe() {
        this(nqf.bvgx, 0.0);
    }

    public nqe(double d) {
        this(nqf.bvgx, d);
    }

    public nqe(nqf nqf2) {
        this(nqf2, nqf2.ajo(0.0));
    }

    public nqe(nqf nqf2, double d) {
        super(nqf2);
        assert (d >= nqf2.bvgt);
        assert (d <= nqf2.bvgu);
        this.glp = d;
    }

    public nqe(nqe nqe2) {
        super(nqe2.ssm());
    }

    public final nqf ssp() {
        return (nqf)this.sqv();
    }

    @Override
    protected final double ssn() {
        return this.glp;
    }

    @Override
    protected final void ajl(double d) {
        this.glp = d;
    }
}

