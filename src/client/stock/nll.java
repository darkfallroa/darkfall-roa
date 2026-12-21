// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class nll
extends nlg {
    public final double buam;

    protected nll() {
        this.buam = 0.0;
    }

    public nll(double d) {
        this.buam = d;
    }

    public boolean aaa(nll nll2) {
        return nfi.aak(this.buam, nll2.buam);
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof nll) {
            return this.aaa((nll)object);
        }
        return super.equals(object);
    }

    public final int aab(nll nll2) {
        double d = this.buam - nll2.buam;
        return (int)Math.signum(d);
    }

    @Override
    protected int aam(nlg nlg2) {
        if (nlg2 instanceof nll) {
            return this.aab((nll)nlg2);
        }
        return this.fjh().compareTo(nlg2.fjh());
    }
}

