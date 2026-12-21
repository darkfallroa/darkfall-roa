// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;

public class nsz {
    public static final Map bvpi = ner.rzk();
    private static Set bvpj = null;

    public static void aaa(nsy nsy2) {
        bvpi.put(new Integer(nsy2.smp()), nsy2);
    }

    public static nsy ebb(int n) {
        return (nsy)bvpi.get(new Integer(n));
    }

    public static Set sws() {
        return bvpj;
    }

    public static void abf(Set set2) {
        bvpj = set2;
    }
}

