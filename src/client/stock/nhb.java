// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import java.util.Map;

class nhb
implements Comparator {
    nhb() {
    }

    public int aaa(Map.Entry entry, Map.Entry entry2) {
        return ((Comparable)entry.getValue()).compareTo((Comparable)entry2.getValue());
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((Map.Entry)object, (Map.Entry)object2);
    }
}

