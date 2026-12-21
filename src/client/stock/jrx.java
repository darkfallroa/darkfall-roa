// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class jrx
implements Comparator {
    jrx() {
    }

    public int aaa(qwk qwk2, qwk qwk3) {
        return qwk2.cjak.compareToIgnoreCase(qwk3.cjak);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((qwk)object, (qwk)object2);
    }
}

