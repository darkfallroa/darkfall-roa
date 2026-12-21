// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class khc
implements Comparator {
    khc() {
    }

    public int aaa(khj khj2, khj khj3) {
        if (khj2.aygs != khj3.aygs) {
            return khj2.aygs ? -1 : 1;
        }
        String string = khj2.aygr == null ? "" : khj2.aygr;
        String string2 = khj3.aygr == null ? "" : khj3.aygr;
        return string.compareToIgnoreCase(string2);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((khj)object, (khj)object2);
    }
}

