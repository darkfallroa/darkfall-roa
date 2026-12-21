// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class rzm
implements Comparator {
    rzm(qye qye2) {
    }

    public int aaa(sdu sdu2, sdu sdu3) {
        return sdu2.aaa(sdu3) ? 1 : -1;
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((sdu)object, (sdu)object2);
    }
}

