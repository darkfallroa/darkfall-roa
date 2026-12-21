// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

public class jtl {
    private hvy jQo;

    public final void clear() {
        this.jQo = null;
    }

    public final int a(hvy hvy2) {
        assert (hvy2 != null);
        int n2 = 1;
        while (hvy2 != null) {
            ++n2;
            if (hvy2.iCF != null) {
                n2 += this.a(hvy2.iCF);
            }
            hvy2 = hvy2.iCG;
        }
        return n2;
    }

    public final hvy bUt() {
        return this.jQo;
    }

    public final void a(hvy hvy2, hvy hvy3, hvy hvy4) {
        assert (hvy2.iCE == null);
        assert (hvy4 == null || hvy4.iCE == hvy3);
        hvy2.iCE = hvy3;
        hvy hvy5 = this.a(hvy3, hvy4);
        if (hvy4 == null ? !s && hvy5 != null && hvy5.iCG != null : (hvy5 == null ? !s && hvy3 != null && hvy4 != hvy3.iCF : !s && hvy5.iCG != hvy4)) {
            throw new AssertionError();
        }
        if (hvy5 == null) {
            if (hvy3 == null) {
                hvy2.iCG = this.jQo;
                this.jQo = hvy2;
            } else {
                hvy2.iCG = hvy3.iCF;
                hvy3.iCF = hvy2;
            }
        } else {
            hvy2.iCG = hvy5.iCG;
            hvy5.iCG = hvy2;
        }
    }

    public final void b(hvy hvy2) {
        hvy hvy3 = hvy2.iCE;
        hvy hvy4 = this.a(hvy3, hvy2);
        if (hvy4 == null) {
            if (hvy3 == null) {
                this.jQo = hvy2.iCG;
            } else {
                hvy3.iCF = hvy2.iCG;
            }
        } else {
            hvy4.iCG = hvy2.iCG;
        }
        hvy2.iCG = null;
        hvy2.iCE = null;
    }

    public final hvy a(hvy hvy2, hvy hvy3) {
        hvy hvy4;
        assert (hvy3 == null || hvy3.iCE == hvy2);
        hvy hvy5 = null;
        hvy hvy6 = hvy4 = hvy2 == null ? this.jQo : hvy2.iCF;
        while (hvy4 != hvy3 && hvy4 != null) {
            hvy5 = hvy4;
            hvy4 = hvy4.iCG;
        }
        if (hvy5 == null) {
            assert (hvy2 == null || hvy2.iCF == hvy3);
        } else {
            assert (hvy5.iCG == hvy3);
            assert (hvy3 == null || hvy5.iCE == hvy3.iCE);
        }
        return hvy5;
    }

    public final void a(hvy hvy2, Comparator comparator, boolean bl2) {
        int n2;
        ArrayList arrayList = this.c(hvy2);
        if (arrayList.size() == 0) {
            return;
        }
        ArrayList arrayList2 = kvs.cgy();
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            hvy hvy3 = (hvy)iterator.next();
            if (hvy3 == null || hvy3.iCF != null) continue;
            arrayList2.add(hvy3);
            iterator.remove();
        }
        Collections.sort(arrayList2, comparator);
        Collections.sort(arrayList, comparator);
        arrayList.addAll(arrayList2);
        if (hvy2 == null) {
            this.jQo = (hvy)arrayList.get(0);
        } else {
            hvy2.iCF = (hvy)arrayList.get(0);
        }
        for (n2 = 1; n2 < arrayList.size(); ++n2) {
            ((hvy)arrayList.get((int)(n2 - 1))).iCG = (hvy)arrayList.get(n2);
        }
        ((hvy)arrayList.get((int)(arrayList.size() - 1))).iCG = null;
        if (bl2) {
            for (n2 = 0; n2 < arrayList.size(); ++n2) {
                this.a((hvy)arrayList.get(n2), comparator, bl2);
            }
        }
    }

    public final ArrayList c(hvy hvy2) {
        hvy hvy3;
        ArrayList<hvy> arrayList = new ArrayList<hvy>();
        hvy hvy4 = hvy3 = hvy2 == null ? this.jQo : hvy2.iCF;
        while (hvy3 != null) {
            arrayList.add(hvy3);
            hvy3 = hvy3.iCG;
        }
        return arrayList;
    }

    public final int d(hvy hvy2) {
        hvy hvy3;
        int n2 = 0;
        hvy hvy4 = hvy3 = hvy2 == null ? this.jQo : hvy2.iCF;
        while (hvy3 != null) {
            ++n2;
            hvy3 = hvy3.iCG;
        }
        return n2;
    }
}

