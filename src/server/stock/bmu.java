// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class bmu
extends hbe {
    public final double iX;

    protected bmu() {
        this.iX = 0.0;
    }

    public bmu(double d2) {
        this.iX = d2;
    }

    public boolean a(bmu bmu2) {
        return hkv.d(this.iX, bmu2.iX);
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof bmu) {
            return this.a((bmu)object);
        }
        return super.equals(object);
    }

    public final int b(bmu bmu2) {
        double d2 = this.iX - bmu2.iX;
        return (int)Math.signum(d2);
    }

    @Override
    protected int b(hbe hbe2) {
        if (hbe2 instanceof bmu) {
            return this.b((bmu)hbe2);
        }
        return this.h().compareTo(hbe2.h());
    }
}

