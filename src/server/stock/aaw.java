// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class aaw
extends hbe {
    private final Enum acA;

    protected aaw() {
        this.acA = null;
    }

    public aaw(Enum enum_) {
        assert (enum_ != null);
        this.acA = enum_;
    }

    @Override
    public String h() {
        return this.acA.name();
    }

    public boolean a(aaw aaw2) {
        return this.acA.equals(aaw2.acA);
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof aaw) {
            return this.a((aaw)object);
        }
        return super.equals(object);
    }

    public final int b(aaw aaw2) {
        return this.acA.compareTo(aaw2.acA);
    }

    @Override
    protected int b(hbe hbe2) {
        if (hbe2 instanceof aaw) {
            aaw aaw2 = this.c(hbe2);
            if (this.acA.getClass() == aaw2.acA.getClass()) {
                return this.b(aaw2);
            }
        }
        return this.h().compareTo(hbe2.h());
    }

    private aaw c(hbe hbe2) {
        return (aaw)hbe2;
    }
}

