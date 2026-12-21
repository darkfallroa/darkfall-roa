// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public final class rjg {
    private rjg() {
    }

    public static Map aaa(Map map2, Set set2, int n, float f, int n2) {
        HashMap<Integer, Integer> hashMap = new HashMap<Integer, Integer>();
        if (n <= 0) {
            return hashMap;
        }
        HashSet<Integer> hashSet = new HashSet<Integer>();
        if (set2 != null) {
            hashSet.addAll(set2);
        }
        double d = 0.0;
        if (map2 != null) {
            for (Map.Entry entry : map2.entrySet()) {
                double d2 = Math.abs((Double)entry.getValue());
                if (d2 <= 0.0) continue;
                hashSet.add((Integer)entry.getKey());
                d += d2;
            }
        }
        if (hashSet.isEmpty()) {
            return hashMap;
        }
        int n3 = (int)((float)n * Math.max(0.0f, Math.min(1.0f, f)));
        int n4 = n - n3;
        int n5 = n4 / hashSet.size();
        for (Integer n6 : hashSet) {
            int n7 = n5;
            if (d > 0.0 && map2.containsKey(n6)) {
                n7 += (int)((double)n3 * (Math.abs((Double)map2.get(n6)) / d));
            }
            if (n7 > n2) {
                n7 = n2;
            }
            if (n7 <= 0) continue;
            hashMap.put(n6, n7);
        }
        return hashMap;
    }

    public static Map aaa(Set set2, int n, int n2) {
        HashMap<Integer, Integer> hashMap = new HashMap<Integer, Integer>();
        if (set2 == null || set2.isEmpty() || n <= 0) {
            return hashMap;
        }
        int n3 = n / set2.size();
        if (n3 > n2) {
            n3 = n2;
        }
        if (n3 <= 0) {
            return hashMap;
        }
        for (Integer n4 : set2) {
            hashMap.put(n4, n3);
        }
        return hashMap;
    }
}

