// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class jdr
implements Comparator {
    final /* synthetic */ jdq atlg;

    jdr(jdq jdq2) {
        this.atlg = jdq2;
    }

    public int aaa(hsc hsc2, hsc hsc3) {
        float f = this.atlg.abd(hsc2);
        float f2 = this.atlg.abd(hsc3);
        return Float.compare(f2, f);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((hsc)object, (hsc)object2);
    }
}

