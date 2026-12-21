// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import spenefett.util.SFGUID;

public final class rpb {
    public static final int cpiz = -7001;
    public static final long cpja = 30000L;
    public static final long cpjb = 120000L;

    private rpb() {
    }

    public static void aaa(fbq fbq2, SFGUID sFGUID, String string, int n) {
        SFGUID sFGUID2 = sFGUID == null ? SFGUID.DUMMY_GUID : sFGUID;
        fbq2.blt(10);
        fbq2.ahp(sFGUID2);
        fbq2.bgu(sFGUID2);
        fbq2.egv(n < 0 ? -1 : n);
        fbq2.cbh(string == null ? "" : string);
    }

    public static int aah(fbq fbq2) {
        int n = fbq2.usd();
        return n < 0 ? -1 : n;
    }

    public static String aai(fbq fbq2) {
        return fbq2.use();
    }

    public static boolean aaa(boolean bl, boolean bl2, long l, long l2, long l3, long l4) {
        if (l3 < 0L || bl != bl2) {
            return true;
        }
        if (l < 0L != l2 < 0L) {
            return true;
        }
        if (l2 >= 0L && rpb.aaa(l, l2, 30000L, l4)) {
            return true;
        }
        return l4 - l3 >= 120000L;
    }

    public static boolean aaa(long l, long l2, long l3, long l4) {
        return Math.abs(Math.max(l, l4) - Math.max(l2, l4)) > l3;
    }

    public static void aab(qco qco2, Map map2) {
        if (qco2 == null || map2 == null || map2.isEmpty()) {
            return;
        }
        int[] nArray = rpb.adj(qco2.cqyz);
        int[] nArray2 = rpb.adj(qco2.cqza);
        int[] nArray3 = rpb.adj(qco2.cqzb);
        int[] nArray4 = rpb.adj(qco2.cqzc);
        int n = nArray.length;
        if (nArray2.length != n || nArray3.length != n || nArray4.length != n) {
            return;
        }
        int n2 = n + map2.size();
        int[] nArray5 = Arrays.copyOf(nArray, n2);
        int[] nArray6 = Arrays.copyOf(nArray2, n2);
        int[] nArray7 = Arrays.copyOf(nArray3, n2);
        int[] nArray8 = Arrays.copyOf(nArray4, n2);
        int n3 = n;
        for (Map.Entry entry : map2.entrySet()) {
            nArray5[n3] = (Integer)entry.getKey();
            nArray6[n3] = -7001;
            nArray7[n3] = Math.max(0, (Integer)entry.getValue());
            nArray8[n3] = 0;
            ++n3;
        }
        qco2.cqyz = nArray5;
        qco2.cqza = nArray6;
        qco2.cqzb = nArray7;
        qco2.cqzc = nArray8;
    }

    public static void aaf(qco qco2) {
        if (qco2 == null || qco2.cqza == null) {
            return;
        }
        int[] nArray = qco2.cqza;
        int n = 0;
        for (int n2 : nArray) {
            if (n2 == -7001) continue;
            ++n;
        }
        if (n == nArray.length) {
            return;
        }
        int[] nArray2 = rpb.adj(qco2.cqyz);
        int[] nArray3 = rpb.adj(qco2.cqzb);
        int[] nArray4 = rpb.adj(qco2.cqzc);
        int[] nArray5 = new int[n];
        int[] nArray6 = new int[n];
        int[] nArray7 = new int[n];
        int[] nArray8 = new int[n];
        int n3 = 0;
        for (int i = 0; i < nArray.length; ++i) {
            if (nArray[i] == -7001) continue;
            nArray5[n3] = i < nArray2.length ? nArray2[i] : 0;
            nArray6[n3] = nArray[i];
            nArray7[n3] = i < nArray3.length ? nArray3[i] : 0;
            nArray8[n3] = i < nArray4.length ? nArray4[i] : 0;
            ++n3;
        }
        qco2.cqyz = nArray5;
        qco2.cqza = nArray6;
        qco2.cqzb = nArray7;
        qco2.cqzc = nArray8;
    }

    public static Map aag(qco qco2) {
        LinkedHashMap<Integer, Integer> linkedHashMap = new LinkedHashMap<Integer, Integer>();
        if (qco2 == null || qco2.cqza == null || qco2.cqyz == null || qco2.cqzb == null) {
            return linkedHashMap;
        }
        int n = qco2.cqza.length;
        if (qco2.cqyz.length != n || qco2.cqzb.length != n) {
            return linkedHashMap;
        }
        for (int i = 0; i < n; ++i) {
            if (qco2.cqza[i] != -7001) continue;
            linkedHashMap.put(qco2.cqyz[i], Math.max(0, qco2.cqzb[i]));
        }
        return linkedHashMap;
    }

    public static boolean aaa(Map map2, Map map3, long l) {
        if (map2 == null || map3 == null) {
            return map2 == map3;
        }
        if (!map2.keySet().equals(map3.keySet())) {
            return false;
        }
        long l2 = System.currentTimeMillis();
        for (Map.Entry entry : map2.entrySet()) {
            if (!rpb.aaa((Long)entry.getValue(), (Long)map3.get(entry.getKey()), l, l2)) continue;
            return false;
        }
        return true;
    }

    private static int[] adj(int[] nArray) {
        return nArray == null ? new int[]{} : nArray;
    }
}

