// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class lxw
implements Comparator {
    lxw(lxu lxu2) {
    }

    public int compare(Object object, Object object2) {
        int n = ((cpq)object).gsl().compareTo(((cpo)object2).gsl());
        if (n == 0) {
            n = ((cpq)object).dyz().compareTo(((cpq)object2).dyz());
        }
        return n;
    }

    @Override
    public boolean equals(Object object) {
        return false;
    }
}

