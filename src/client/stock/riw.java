// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public final class riw {
    private riw() {
    }

    public static int aaa(List list, rix rix2, int n) {
        return riw.aaa(list, rix2, n, null);
    }

    public static int aaa(List list, rix rix2, int n, String string) {
        int n2 = 0;
        for (int i = 0; list != null && i < list.size(); ++i) {
            int n3;
            Object e = list.get(i);
            if (e == null || (n3 = rix2.afc(e)) <= 0) continue;
            if (n3 == n && (string == null || string.equalsIgnoreCase(rix2.aff(e)))) {
                n2 += Math.max(1, rix2.afd(e));
            }
            n2 += riw.aaa(rix2.afe(e), rix2, n, string);
        }
        return n2;
    }
}

