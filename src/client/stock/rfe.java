// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;

public final class rfe {
    private rfe() {
    }

    public static boolean aaa(Map map2, int n, boolean bl, rff rff2) {
        int n2 = 0;
        for (Object v : map2.values()) {
            if (rff2.aes(v)) continue;
            ++n2;
        }
        for (Object v : map2.values()) {
            rff2.aet(v);
            if (rff2.aes(v)) {
                if (!bl || n2 >= n || !rff2.aeu(v)) continue;
                ++n2;
                continue;
            }
            if (rff2.aev(v)) {
                if (!rff2.aew(v)) {
                    return false;
                }
                --n2;
                continue;
            }
            rff2.aex(v);
        }
        for (int i = n - map2.size(); i > 0; --i) {
            rff2.wos();
        }
        rfe.aaa(map2, n, rff2);
        return true;
    }

    private static void aaa(Map map2, int n, rff rff2) {
        while (map2.size() > n) {
            Object var3_3 = null;
            double d = 0.0;
            for (Map.Entry entry : map2.entrySet()) {
                Object v = entry.getValue();
                if (!rff2.aes(v)) continue;
                double d2 = rff2.aey(v);
                if (var3_3 != null && !(d2 > d)) continue;
                var3_3 = entry.getKey();
                d = d2;
            }
            if (var3_3 == null) {
                return;
            }
            map2.remove(var3_3);
        }
    }
}

