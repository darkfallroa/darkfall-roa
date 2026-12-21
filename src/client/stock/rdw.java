// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class rdw
implements Comparator {
    rdw(bne bne2) {
    }

    public int aaa(bmi bmi2, bmi bmi3) {
        int n;
        int n2 = bmi2 == null ? Integer.MAX_VALUE : bmi2.dxq();
        int n3 = n = bmi3 == null ? Integer.MAX_VALUE : bmi3.dxq();
        return n2 < n ? -1 : (n2 > n ? 1 : 0);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((bmi)object, (bmi)object2);
    }
}

