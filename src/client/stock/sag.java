// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class sag
implements Comparator {
    sag(irh irh2) {
    }

    public int aaa(huc huc2, huc huc3) {
        return irh.aac(huc2).compareToIgnoreCase(irh.aac(huc3));
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((huc)object, (huc)object2);
    }
}

