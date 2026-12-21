// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import java.util.Map;

class dxh
implements Comparator {
    dxh(dxg dxg2) {
    }

    public int aaa(Map.Entry entry, Map.Entry entry2) {
        return (Integer)entry2.getValue() - (Integer)entry.getValue();
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((Map.Entry)object, (Map.Entry)object2);
    }
}

