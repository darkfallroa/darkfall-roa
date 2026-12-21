// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class ryv
implements Comparator {
    ryv() {
    }

    public int aaa(nfm nfm2, nfm nfm3) {
        return nfm2.bsyt.compareToIgnoreCase(nfm3.bsyt);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((nfm)object, (nfm)object2);
    }
}

