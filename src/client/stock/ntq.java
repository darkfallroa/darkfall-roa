// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;

public class ntq {
    public static String bvqz;
    public static Map bvra;
    public static List bvrb;
    public static int bvrc;
    private static lul bvre;
    private static luo bvrd;

    private ntq() {
    }

    public static void swz() {
        bvra = ner.rzk();
        bvrb = ner.rzj();
        bvrc = 0;
    }

    public static void aft(List list) {
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            lqo lqo2 = (lqo)list.get(i);
            if (!lqo2.exists() || !lqo2.isFile()) continue;
            String string = bvre.aaq(lqo2);
            ntr ntr2 = (ntr)bvra.get(string = string.toLowerCase());
            if (ntr2 == null) {
                ntr2 = new ntr(string, 0);
            }
            ntr2.ebc(ntr2.sxa() + 1);
            bvra.put(string, ntr2);
            ++bvrc;
        }
    }

    static {
        bvra = ner.rzk();
        bvrb = ner.rzj();
        bvrc = 0;
        bvre = new lul();
        bvrd = new luo();
    }
}

