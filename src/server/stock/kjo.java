// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class kjo {
    public static final int kxD = 1;
    public static final int kxE = 2;
    public static final int kxF = 3;
    public static final int kxG = 4;
    public static final int kxH = 5;
    public static final int xJ = 6;
    public static final int xK = 7;
    public static final int xL = 8;
    private static String[] kxI = new String[]{"Undefined GamelogicFunction", "gf_Death Animation Timer Length", "gf_Enter Death Percentage", "gf_GankMode Timer Long", "gf_GankMode Timer Short", "gf_Spell Failure", "gf_Stats Archery Penalty", "gf_Stats Magic Penalty", "gf_Stats Melee Penalty"};

    public static int qn(String string) {
        if (string == null) {
            return -1;
        }
        int n2 = kxI.length;
        for (int i2 = 1; i2 < n2; ++i2) {
            if (!kxI[i2].equalsIgnoreCase(string)) continue;
            return i2;
        }
        return -1;
    }

    public static String Hq(int n2) {
        if (n2 <= 0 || n2 >= kxI.length) {
            return null;
        }
        return kxI[n2];
    }

    private kjo() {
    }
}

