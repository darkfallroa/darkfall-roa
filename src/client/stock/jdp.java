// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class jdp
implements Comparator {
    final /* synthetic */ jdo atlf;

    jdp(jdo jdo2) {
        this.atlf = jdo2;
    }

    public int aaa(hsc hsc2, hsc hsc3) {
        float f = jdo.aaa(this.atlf, hsc2);
        float f2 = jdo.aab(this.atlf, hsc3);
        return Float.compare(f2, f);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((hsc)object, (hsc)object2);
    }
}

