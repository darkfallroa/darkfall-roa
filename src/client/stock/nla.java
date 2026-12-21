// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class nla
implements Comparator {
    private final Comparator btzw;

    public nla(Comparator comparator) {
        this.btzw = comparator;
    }

    public int aaa(nkz nkz2, nkz nkz3) {
        return this.btzw.compare(nkz2.btzv, nkz3.btzv);
    }

    @Override
    public boolean equals(Object object) {
        return this == object;
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((nkz)object, (nkz)object2);
    }
}

