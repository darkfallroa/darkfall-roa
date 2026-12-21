// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class jdv
implements Comparator {
    final /* synthetic */ jdu atli;

    jdv(jdu jdu2) {
        this.atli = jdu2;
    }

    public int aaa(hsc hsc2, hsc hsc3) {
        int n = this.atli.abf(hsc2);
        int n2 = this.atli.abf(hsc3);
        return n2 - n;
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((hsc)object, (hsc)object2);
    }
}

