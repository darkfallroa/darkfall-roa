// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import java.util.Map;

class awj
implements Comparator {
    private awj() {
    }

    public int compare(Map.Entry entry, Map.Entry entry2) {
        return ((Comparable)entry.getValue()).compareTo(entry2.getValue());
    }

    /* synthetic */ awj(fkd fkd2) {
        this();
    }
}

