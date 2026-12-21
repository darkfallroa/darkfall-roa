// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class iym
implements Comparator {
    final /* synthetic */ iyk asso;

    iym(iyk iyk2) {
        this.asso = iyk2;
    }

    public int aaa(cce cce2, cce cce3) {
        int n;
        int n2 = this.asso.aab(cce2);
        if (n2 != (n = this.asso.aab(cce3))) {
            return n2 - n;
        }
        return cce2.ID - cce3.ID;
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((cce)object, (cce)object2);
    }
}

