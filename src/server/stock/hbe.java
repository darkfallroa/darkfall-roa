// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class hbe
implements Comparable {
    protected hbe() {
    }

    public final int j(hbe hbe2) {
        return this.b(hbe2);
    }

    public abstract String h();

    public final String toString() {
        return super.toString() + ": '" + this.h() + "'";
    }

    public boolean k(hbe hbe2) {
        return this.h().equals(hbe2.h());
    }

    public boolean equals(Object object) {
        if (object instanceof hbe) {
            return this.k((hbe)object);
        }
        assert (false);
        return super.equals(object);
    }

    protected int b(hbe hbe2) {
        return this.h().compareTo(hbe2.h());
    }
}

