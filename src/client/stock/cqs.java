// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cqs {
    public static final int qtv = 1;
    public static final int qtw = 2;
    public static final int qtx = 3;
    public static final int qty = 4;
    public static final int qtz = 5;
    public static final int qua = 6;
    public static final int qub = 7;
    public static final int quc = 8;
    private static String[] qud = new String[]{"Undefined GamelogicFunction", "gf_Death Animation Timer Length", "gf_Enter Death Percentage", "gf_GankMode Timer Long", "gf_GankMode Timer Short", "gf_Spell Failure", "gf_Stats Archery Penalty", "gf_Stats Magic Penalty", "gf_Stats Melee Penalty"};

    public static int aog(String string) {
        if (string == null) {
            return -1;
        }
        int n = qud.length;
        for (int i = 1; i < n; ++i) {
            if (!qud[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        return -1;
    }

    public static String bhm(int n) {
        if (n <= 0 || n >= qud.length) {
            return null;
        }
        return qud[n];
    }

    private cqs() {
    }
}

