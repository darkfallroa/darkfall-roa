// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
abstract class nlo
extends nlg {
    protected final float buau;

    protected nlo() {
        this.buau = 0.0f;
    }

    public nlo(float f) {
        this.buau = f;
    }

    public boolean aaa(nlo nlo2) {
        return nfu.abs(this.buau, nlo2.buau);
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof nlo) {
            return this.aaa((nlo)object);
        }
        return super.equals(object);
    }

    public final int aab(nlo nlo2) {
        return (int)(this.buau - nlo2.buau);
    }

    @Override
    protected int aam(nlg nlg2) {
        if (nlg2 instanceof nlo) {
            return this.aab((nlo)nlg2);
        }
        return this.fjh().compareTo(nlg2.fjh());
    }
}

