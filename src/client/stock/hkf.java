// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hkf {
    public final hry almk;

    public hkf(hry hry2) {
        this.almk = hry2;
    }

    public boolean aaa(hkf hkf2) {
        return this.almk.aac(hkf2.almk);
    }

    public boolean equals(Object object) {
        if (object instanceof hkf) {
            return this.aaa((hkf)object);
        }
        assert (false);
        return false;
    }

    public int hashCode() {
        return this.almk.hashCode();
    }
}

