// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class jdt
implements Comparator {
    final /* synthetic */ jds atlh;

    jdt(jds jds2) {
        this.atlh = jds2;
    }

    public int aaa(hsc hsc2, hsc hsc3) {
        float f = this.atlh.abe(hsc2);
        float f2 = this.atlh.abe(hsc3);
        return Float.compare(f2, f);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((hsc)object, (hsc)object2);
    }
}

