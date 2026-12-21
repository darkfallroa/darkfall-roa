// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class lbj
implements Comparator {
    lbj(lbi lbi2) {
    }

    public int aaa(nje nje2, nje nje3) {
        int n = nje2.aac(nje3);
        if (n == 0) {
            n = nje2.getName().compareTo(nje3.getName());
        }
        return n;
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((nje)object, (nje)object2);
    }
}

