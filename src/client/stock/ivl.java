// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class ivl
implements Comparator {
    ivl() {
    }

    public int aaa(ivm ivm2, ivm ivm3) {
        float f = ivm3.ashe - ivm2.ashe;
        if (f < 0.0f) {
            return -1;
        }
        if (f > 0.0f) {
            return 1;
        }
        return 0;
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((ivm)object, (ivm)object2);
    }
}

