// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ell {
    public final aur fqV;

    public ell(aur aur2) {
        this.fqV = aur2;
    }

    public boolean a(ell ell2) {
        return this.fqV.d(ell2.fqV);
    }

    public boolean equals(Object object) {
        if (object instanceof ell) {
            return this.a((ell)object);
        }
        assert (false);
        return false;
    }

    public int hashCode() {
        return this.fqV.hashCode();
    }
}

