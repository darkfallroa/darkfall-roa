// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class eax {
    public static final int aawy = 1;
    public static final int aawz = 2;
    public static final int aaxa = 3;
    public static final int aaxb = 4;
    private static final String[] aaxc = new String[]{"Undefined timer", "Basic Timer", "Infinite Basic Timer", "Infinite Repeating Timer", "Repeating Timer"};

    public static int atf(String string) {
        if (string == null) {
            return -1;
        }
        int n = aaxc.length;
        for (int i = 0; i < n; ++i) {
            if (!aaxc[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        return -1;
    }

    public static String chg(int n) {
        if (n <= 0 || n >= aaxc.length) {
            return null;
        }
        return aaxc[n];
    }

    private eax() {
    }
}

