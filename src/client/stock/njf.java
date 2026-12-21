// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class njf
implements Comparator {
    njf() {
    }

    public int aaa(nje nje2, nje nje3) {
        String string = nje2.getResourceName();
        String string2 = nje3.getResourceName();
        return string.compareTo(string2);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((nje)object, (nje)object2);
    }
}

