// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class iyn
implements Comparator {
    iyn(iyk iyk2) {
    }

    public int aaa(cce cce2, cce cce3) {
        if (cce2.fft != cce3.fft) {
            return cce2.fft ? 1 : -1;
        }
        return cce2.ID - cce3.ID;
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((cce)object, (cce)object2);
    }
}

