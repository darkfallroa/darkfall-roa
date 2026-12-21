// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class qdb
implements Comparator {
    qdb() {
    }

    public int aaa(qdf qdf2, qdf qdf3) {
        if (qdf2.cdvh != qdf3.cdvh) {
            return qdf3.cdvh - qdf2.cdvh;
        }
        int n = qdf2.cdvf.compareTo(qdf3.cdvf);
        if (n != 0) {
            return n;
        }
        return qdf2.cdvg - qdf3.cdvg;
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((qdf)object, (qdf)object2);
    }
}

