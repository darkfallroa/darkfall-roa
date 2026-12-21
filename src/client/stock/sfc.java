// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class sfc
implements Comparator {
    sfc() {
    }

    public int aaa(sfe sfe2, sfe sfe3) {
        return sfe2.cvdz.ykp() - sfe3.cvdz.ykp();
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((sfe)object, (sfe)object2);
    }
}

