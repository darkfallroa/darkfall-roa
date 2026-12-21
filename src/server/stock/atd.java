// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class atd
implements Comparator {
    final /* synthetic */ dax bbP;

    atd(dax dax2) {
        this.bbP = dax2;
    }

    public int compare(Object object, Object object2) {
        return ((kzt)object).getResourceName().compareTo(((kzt)object2).getResourceName());
    }

    @Override
    public boolean equals(Object object) {
        return false;
    }
}

