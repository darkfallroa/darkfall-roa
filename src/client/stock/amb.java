// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class amb
implements Comparator {
    final /* synthetic */ aiq ewl;
    final /* synthetic */ cet ewm;

    amb(aiq aiq2, cet cet2) {
        this.ewl = aiq2;
        this.ewm = cet2;
    }

    public int aab(cdi cdi2, cdi cdi3) {
        boolean bl;
        boolean bl2 = ama.aaa(this.ewl, cdi2, this.ewm) && ama.aaa(cdi2, this.ewm);
        boolean bl3 = bl = ama.aaa(this.ewl, cdi3, this.ewm) && ama.aaa(cdi3, this.ewm);
        if (bl2 == bl) {
            return 0;
        }
        return bl2 ? 1 : -1;
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aab((cdi)object, (cdi)object2);
    }
}

