// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class hcu {
    public final int hTK;
    public final int hTL;
    static final /* synthetic */ boolean s;

    public hcu(int n2, int n3) {
        this.hTK = n2;
        this.hTL = n3;
    }

    public boolean a(hcu hcu2) {
        return this.hTK == hcu2.hTK && this.hTL == hcu2.hTL;
    }

    public int hashCode() {
        return this.hTL * 10 + this.hTK;
    }

    public boolean equals(Object object) {
        if (!s && !(object instanceof hcu)) {
            throw new AssertionError();
        }
        return this.a((hcu)object);
    }

    static {
        s = !uo.class.desiredAssertionStatus();
    }
}

