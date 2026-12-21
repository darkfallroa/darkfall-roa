// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class qcy
implements Comparator {
    qcy() {
    }

    public int aaa(qcz qcz2, qcz qcz3) {
        if (qcz2.cduk != qcz3.cduk) {
            return qcz3.cduk - qcz2.cduk;
        }
        int n = qcz2.cdug.compareTo(qcz3.cdug);
        if (n != 0) {
            return n;
        }
        if (qcz2.cduh != qcz3.cduh) {
            return qcz2.cduh - qcz3.cduh;
        }
        if (qcz2.cdum != qcz3.cdum) {
            return qcz2.cdum < qcz3.cdum ? -1 : 1;
        }
        if (qcz2.cdul != qcz3.cdul) {
            return qcz2.cdul < qcz3.cdul ? -1 : 1;
        }
        return 0;
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((qcz)object, (qcz)object2);
    }
}

