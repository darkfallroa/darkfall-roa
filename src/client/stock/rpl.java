// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

final class rpl {
    final Map cpla;
    final int[] cplb = new int[24];

    rpl(Map map2) {
        HashMap<String, Integer> hashMap = new HashMap<String, Integer>();
        for (Map.Entry entry : map2.entrySet()) {
            Integer n = (Integer)entry.getValue();
            if (entry.getKey() == null || n == null || n < 0 || n >= this.cplb.length) continue;
            hashMap.put((String)entry.getKey(), n);
            int n2 = n;
            this.cplb[n2] = this.cplb[n2] + 1;
        }
        this.cpla = Collections.unmodifiableMap(hashMap);
    }
}

