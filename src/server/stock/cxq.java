// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
abstract class cxq
extends hbe {
    protected final float ake;

    protected cxq() {
        this.ake = 0.0f;
    }

    public cxq(float f2) {
        this.ake = f2;
    }

    public boolean a(cxq cxq2) {
        return koz.E(this.ake, cxq2.ake);
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof cxq) {
            return this.a((cxq)object);
        }
        return super.equals(object);
    }

    public final int b(cxq cxq2) {
        return (int)(this.ake - cxq2.ake);
    }

    @Override
    protected int b(hbe hbe2) {
        if (hbe2 instanceof cxq) {
            return this.b((cxq)hbe2);
        }
        return this.h().compareTo(hbe2.h());
    }
}

