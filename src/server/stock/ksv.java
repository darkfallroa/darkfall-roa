// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class ksv
extends hbe {
    protected final int Value;

    protected ksv() {
        this.Value = 0;
    }

    public ksv(int n2) {
        this.Value = n2;
    }

    public boolean a(ksv ksv2) {
        return this.Value == ksv2.Value;
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof ksv) {
            return this.a((ksv)object);
        }
        return super.equals(object);
    }

    public final int b(ksv ksv2) {
        return this.Value - ksv2.Value;
    }

    @Override
    protected int b(hbe hbe2) {
        if (hbe2 instanceof ksv) {
            return this.b((ksv)hbe2);
        }
        return this.h().compareTo(hbe2.h());
    }
}

