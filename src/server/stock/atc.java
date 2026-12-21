// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class atc
implements Comparator {
    final /* synthetic */ dax bbP;

    atc(dax dax2) {
        this.bbP = dax2;
    }

    public int compare(Object object, Object object2) {
        int n2 = ((foz)object).getResourceName().compareTo(((kzt)object2).getResourceName());
        if (n2 == 0) {
            n2 = ((foz)object).mN().compareTo(((foz)object2).mN());
        }
        return n2;
    }

    @Override
    public boolean equals(Object object) {
        return false;
    }
}

