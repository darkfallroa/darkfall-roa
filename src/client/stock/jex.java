// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class jex
implements Comparator {
    jex() {
    }

    public int aaa(jfb jfb2, jfb jfb3) {
        int n;
        int n2 = jfb2.atnp != null ? jer.eqp(jfb2.atnp.Type) : 0;
        int n3 = n = jfb3.atnp != null ? jer.eqp(jfb3.atnp.Type) : 0;
        if (n2 > 0 && n > 0 && n2 != n) {
            return n2 < n ? -1 : 1;
        }
        return jfb2.getName().compareTo(jfb3.getName());
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((jfb)object, (jfb)object2);
    }
}

