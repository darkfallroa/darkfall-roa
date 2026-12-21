// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;

public final class rcs {
    private rcs() {
    }

    public static boolean esu(int n) {
        return n == 65973 || n == 65972 || n == 65974 || n == 65975;
    }

    public static String aab(Collection collection, int n) {
        if (n <= 0) {
            return null;
        }
        String string = null;
        for (Object e : collection) {
            nfm nfm2 = (nfm)e;
            if (nfm2.bsyu != n) continue;
            if (string != null && !string.equals(nfm2.clld)) {
                return null;
            }
            string = nfm2.clld;
        }
        return string;
    }
}

