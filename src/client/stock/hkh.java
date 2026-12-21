// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.Set;

public class hkh
extends hkf {
    public final int almm;
    public final hkg almn;
    public final int almo;
    public final Set almp;

    public hkh(int n, hkg hkg2, hry hry2, int n2, Set set2) {
        super(hry2);
        this.almm = n;
        this.almn = hkg2;
        this.almo = n2;
        this.almp = Collections.unmodifiableSet(set2);
    }

    public boolean aaa(hkh hkh2) {
        return this.almk.aac(hkh2.almk) && this.almm == hkh2.almm;
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof hkh) {
            return this.aaa((hkh)object);
        }
        assert (false);
        return false;
    }

    @Override
    public int hashCode() {
        return this.almk.hashCode() * this.almm;
    }
}

