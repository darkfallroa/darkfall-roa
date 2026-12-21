// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class hsd
implements Comparator {
    hsd() {
    }

    public int aaa(afm afm2, afm afm3) {
        String string = afm2.anh();
        String string2 = afm3.anh();
        return string.compareTo(string2);
    }

    @Override
    public boolean equals(Object object) {
        return super.equals(object);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((afm)object, (afm)object2);
    }
}

