// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import java.util.Map;

class rie
implements Comparator {
    rie() {
    }

    public int aaa(Map.Entry entry, Map.Entry entry2) {
        return Float.compare(((Float)entry2.getValue()).floatValue(), ((Float)entry.getValue()).floatValue());
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((Map.Entry)object, (Map.Entry)object2);
    }
}

