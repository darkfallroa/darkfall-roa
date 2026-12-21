// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class rlf
implements Comparator {
    rlf() {
    }

    public int aaa(rlg rlg2, rlg rlg3) {
        return Double.compare(rlg3.cnrd == 0.0 ? rlg3.cnrc : rlg3.cnrd, rlg2.cnrd == 0.0 ? rlg2.cnrc : rlg2.cnrd);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((rlg)object, (rlg)object2);
    }
}

