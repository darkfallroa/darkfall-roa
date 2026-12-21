// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Iterator;

class jl
implements aps {
    final /* synthetic */ ewy oQ;

    jl(ewy ewy2) {
        this.oQ = ewy2;
    }

    public void a(huh huh2) {
        Iterator iterator;
        int n2;
        if (ewy.a(this.oQ) == null) {
            ewy.a(this.oQ, huh2.cC());
        }
        if (!ewy.a(this.oQ).equals(huh2.cC())) {
            return;
        }
        int n3 = huh2.izZ.length;
        if (n3 >= 10) {
            n3 = 10;
        }
        HashMap hashMap = new HashMap();
        for (n2 = 0; n2 < n3; ++n2) {
            iterator = huh2.izZ[n2].baY;
            hashMap.put(iterator, huh2.izZ[n2]);
        }
        n2 = 0;
        for (hbe hbe2 : hashMap.keySet()) {
            avf avf2;
            bqy bqy2 = (bqy)hashMap.get(hbe2);
            if (ewy.b(this.oQ).containsKey(hbe2)) {
                avf2 = (avf)ewy.b(this.oQ).get(hbe2);
                avf2.a(bqy2.OB, bqy2.baY, bqy2.cLL, bqy2.cLK, bqy2.cLM, bqy2.Color, bqy2.kS, bqy2.Ld, bqy2.Le);
                continue;
            }
            avf2 = new avf(hbe2);
            ewy.b(this.oQ).put(hbe2, avf2);
            avf2.a(bqy2.OB, bqy2.baY, bqy2.cLL, bqy2.cLK, bqy2.cLM, bqy2.Color, bqy2.kS, bqy2.Ld, bqy2.Le);
            n2 = 1;
        }
        iterator = ewy.b(this.oQ).keySet().iterator();
        while (iterator.hasNext()) {
            hbe hbe2;
            hbe2 = (hbe)iterator.next();
            if (hashMap.containsKey(hbe2)) continue;
            n2 = 1;
            iterator.remove();
        }
        if (n2 != 0) {
            ewy.c(this.oQ).aKM();
        }
    }
}

