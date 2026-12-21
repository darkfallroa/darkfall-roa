// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

public class nkw {
    private nkx btzn;

    public final void slp() {
        this.btzn = null;
    }

    public final int aaa(nkx nkx2) {
        assert (nkx2 != null);
        int n = 1;
        while (nkx2 != null) {
            ++n;
            if (nkx2.btzq != null) {
                n += this.aaa(nkx2.btzq);
            }
            nkx2 = nkx2.btzr;
        }
        return n;
    }

    public final nkx slq() {
        return this.btzn;
    }

    public final void aaa(nkx nkx2, nkx nkx3, nkx nkx4) {
        assert (nkx2.btzp == null);
        assert (nkx4 == null || nkx4.btzp == nkx3);
        nkx2.btzp = nkx3;
        nkx nkx5 = this.aaa(nkx3, nkx4);
        if (nkx4 == null ? !btzo && nkx5 != null && nkx5.btzr != null : (nkx5 == null ? !btzo && nkx3 != null && nkx4 != nkx3.btzq : !btzo && nkx5.btzr != nkx4)) {
            throw new AssertionError();
        }
        if (nkx5 == null) {
            if (nkx3 == null) {
                nkx2.btzr = this.btzn;
                this.btzn = nkx2;
            } else {
                nkx2.btzr = nkx3.btzq;
                nkx3.btzq = nkx2;
            }
        } else {
            nkx2.btzr = nkx5.btzr;
            nkx5.btzr = nkx2;
        }
    }

    public final void aab(nkx nkx2) {
        nkx nkx3 = nkx2.btzp;
        nkx nkx4 = this.aaa(nkx3, nkx2);
        if (nkx4 == null) {
            if (nkx3 == null) {
                this.btzn = nkx2.btzr;
            } else {
                nkx3.btzq = nkx2.btzr;
            }
        } else {
            nkx4.btzr = nkx2.btzr;
        }
        nkx2.btzr = null;
        nkx2.btzp = null;
    }

    public final nkx aaa(nkx nkx2, nkx nkx3) {
        nkx nkx4;
        assert (nkx3 == null || nkx3.btzp == nkx2);
        nkx nkx5 = null;
        nkx nkx6 = nkx4 = nkx2 == null ? this.btzn : nkx2.btzq;
        while (nkx4 != nkx3 && nkx4 != null) {
            nkx5 = nkx4;
            nkx4 = nkx4.btzr;
        }
        if (nkx5 == null) {
            assert (nkx2 == null || nkx2.btzq == nkx3);
        } else {
            assert (nkx5.btzr == nkx3);
            assert (nkx3 == null || nkx5.btzp == nkx3.btzp);
        }
        return nkx5;
    }

    public final void aaa(nkx nkx2, Comparator comparator, boolean bl) {
        int n;
        ArrayList arrayList = this.aac(nkx2);
        if (arrayList.size() == 0) {
            return;
        }
        ArrayList arrayList2 = ner.rzj();
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            nkx nkx3 = (nkx)iterator.next();
            if (nkx3 == null || nkx3.btzq != null) continue;
            arrayList2.add(nkx3);
            iterator.remove();
        }
        Collections.sort(arrayList2, comparator);
        Collections.sort(arrayList, comparator);
        arrayList.addAll(arrayList2);
        if (nkx2 == null) {
            this.btzn = (nkx)arrayList.get(0);
        } else {
            nkx2.btzq = (nkx)arrayList.get(0);
        }
        for (n = 1; n < arrayList.size(); ++n) {
            ((nkx)arrayList.get((int)(n - 1))).btzr = (nkx)arrayList.get(n);
        }
        ((nkx)arrayList.get((int)(arrayList.size() - 1))).btzr = null;
        if (bl) {
            for (n = 0; n < arrayList.size(); ++n) {
                this.aaa((nkx)arrayList.get(n), comparator, bl);
            }
        }
    }

    public final ArrayList aac(nkx nkx2) {
        nkx nkx3;
        ArrayList<nkx> arrayList = new ArrayList<nkx>();
        nkx nkx4 = nkx3 = nkx2 == null ? this.btzn : nkx2.btzq;
        while (nkx3 != null) {
            arrayList.add(nkx3);
            nkx3 = nkx3.btzr;
        }
        return arrayList;
    }

    public final int aad(nkx nkx2) {
        nkx nkx3;
        int n = 0;
        nkx nkx4 = nkx3 = nkx2 == null ? this.btzn : nkx2.btzq;
        while (nkx3 != null) {
            ++n;
            nkx3 = nkx3.btzr;
        }
        return n;
    }
}

