// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class nlr
extends nlg {
    protected final int buaz;

    protected nlr() {
        this.buaz = 0;
    }

    public nlr(int n) {
        this.buaz = n;
    }

    public final int ysa() {
        return this.buaz;
    }

    public boolean aaa(nlr nlr2) {
        return this.buaz == nlr2.buaz;
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof nlr) {
            return this.aaa((nlr)object);
        }
        return super.equals(object);
    }

    public final int aab(nlr nlr2) {
        return this.buaz - nlr2.buaz;
    }

    @Override
    protected int aam(nlg nlg2) {
        if (nlg2 instanceof nlr) {
            return this.aab((nlr)nlg2);
        }
        return this.fjh().compareTo(nlg2.fjh());
    }
}

