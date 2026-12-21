// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class scb
implements Comparator {
    scb(sbz sbz2) {
    }

    public int aab(Integer n, Integer n2) {
        return sbz.fop(n).compareToIgnoreCase(sbz.fop(n2));
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aab((Integer)object, (Integer)object2);
    }
}

