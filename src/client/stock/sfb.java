// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class sfb
implements Comparator {
    sfb() {
    }

    public int aaa(sfe sfe2, sfe sfe3) {
        return sfe3.atto - sfe2.atto;
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((sfe)object, (sfe)object2);
    }
}

