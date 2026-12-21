// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class qdc
implements Comparator {
    qdc() {
    }

    public int aaa(qde qde2, qde qde3) {
        int n = qde2.cduy.compareTo(qde3.cduy);
        if (n != 0) {
            return n;
        }
        return qde2.cdva - qde3.cdva;
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((qde)object, (qde)object2);
    }
}

