// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.Set;

public class gb
extends ell {
    public final int kq;
    public final grk kr;
    public final int ks;
    public final Set kt;

    public gb(int n2, grk grk2, aur aur2, int n3, Set set) {
        super(aur2);
        this.kq = n2;
        this.kr = grk2;
        this.ks = n3;
        this.kt = Collections.unmodifiableSet(set);
    }

    public boolean a(gb gb2) {
        return this.fqV.d(gb2.fqV) && this.kq == gb2.kq;
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof gb) {
            return this.a((gb)object);
        }
        assert (false);
        return false;
    }

    @Override
    public int hashCode() {
        return this.fqV.hashCode() * this.kq;
    }
}

