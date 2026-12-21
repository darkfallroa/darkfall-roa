// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import java.util.Map;

class nha
implements Comparator {
    nha() {
    }

    public int aaa(Map.Entry entry, Map.Entry entry2) {
        nlc nlc2 = (nlc)entry.getValue();
        nlc nlc3 = (nlc)entry2.getValue();
        if (((Float)nlc2.bszx).floatValue() > ((Float)nlc3.bszx).floatValue()) {
            return -1;
        }
        if (((Float)nlc2.bszx).floatValue() == ((Float)nlc3.bszx).floatValue()) {
            return 0;
        }
        return 1;
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((Map.Entry)object, (Map.Entry)object2);
    }
}

