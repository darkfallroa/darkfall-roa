// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import java.util.Map;

class dac
implements Comparator {
    dac(daa daa2) {
    }

    public int aaa(Map.Entry entry, Map.Entry entry2) {
        if (entry.getKey() == daa.taz) {
            return 1;
        }
        if (entry2.getKey() == daa.taz) {
            return -1;
        }
        return ((daf)entry2.getValue()).hyv().compareTo(((daf)entry.getValue()).hyv());
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((Map.Entry)object, (Map.Entry)object2);
    }
}

