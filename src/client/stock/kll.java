// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class kll
implements Comparator {
    kll(klh klh2) {
    }

    public int aaa(adg adg2, adg adg3) {
        return adg2.Name.compareTo(adg3.Name);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((adg)object, (adg)object2);
    }
}

