// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class sfa
implements Comparator {
    sfa(sey sey2) {
    }

    public int aaa(sfe sfe2, sfe sfe3) {
        if (sfe2.atto != sfe3.atto) {
            return sfe3.atto - sfe2.atto;
        }
        if (sfe2.cvdz.cvdx != sfe3.cvdz.cvdx) {
            return sfe2.cvdz.cvdx - sfe3.cvdz.cvdx;
        }
        return sfe2.cvdz.X - sfe3.cvdz.X;
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((sfe)object, (sfe)object2);
    }
}

