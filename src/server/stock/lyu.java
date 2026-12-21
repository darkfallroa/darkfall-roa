// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class lyu {
    public static final int lCh = 1;
    public static final int lCi = 2;
    public static final int lCj = 3;
    public static final int lCk = 4;
    private static final String[] lCl = new String[]{"Undefined timer", "Basic Timer", "Infinite Basic Timer", "Infinite Repeating Timer", "Repeating Timer"};

    public static int so(String string) {
        if (string == null) {
            return -1;
        }
        int n2 = lCl.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!lCl[i2].equalsIgnoreCase(string)) continue;
            return i2;
        }
        return -1;
    }

    public static String Md(int n2) {
        if (n2 <= 0 || n2 >= lCl.length) {
            return null;
        }
        return lCl[n2];
    }

    private lyu() {
    }
}

