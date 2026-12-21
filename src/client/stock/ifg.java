// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class ifg
implements Comparator {
    ifg(ife ife2) {
    }

    public int aaa(hsa hsa2, hsa hsa3) {
        return hsa2.mip().compareTo(hsa3.mip());
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((hsa)object, (hsa)object2);
    }
}

