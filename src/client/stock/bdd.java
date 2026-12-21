// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class bdd
implements Comparator {
    bdd() {
    }

    public int aaa(dhf dhf2, dhf dhf3) {
        float f;
        float f2 = dhf2.cce();
        if (f2 > (f = dhf3.cce())) {
            return -1;
        }
        if (f2 < f) {
            return 1;
        }
        return dhf2.aaf(dhf3);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((dhf)object, (dhf)object2);
    }
}

