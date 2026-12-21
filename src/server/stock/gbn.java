// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import java.util.Map;

class gbn
implements Comparator {
    private gbn() {
    }

    public int compare(Map.Entry entry, Map.Entry entry2) {
        hir hir2 = (hir)entry.getValue();
        hir hir3 = (hir)entry2.getValue();
        if (((Float)hir2.fGK).floatValue() > ((Float)hir3.fGK).floatValue()) {
            return -1;
        }
        if (((Float)hir2.fGK).floatValue() == ((Float)hir3.fGK).floatValue()) {
            return 0;
        }
        return 1;
    }

    /* synthetic */ gbn(fkd fkd2) {
        this();
    }
}

