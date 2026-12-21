// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class jym {
    public static String[] jVI = new String[]{"ALT", "CTRL", "SHIFT"};
    public static final int jVJ = 1;
    public static final int jVK = 2;
    public static final int jVL = 4;
    public static final int COUNT = 3;

    public static String getName(int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        int n3 = 1;
        for (int i2 = 0; i2 < jVI.length; ++i2) {
            if ((n2 & n3) != 0) {
                if (stringBuilder.length() > 0) {
                    stringBuilder.append("+");
                }
                stringBuilder.append(jVI[i2]);
                n2 &= ~n3;
            }
            n3 <<= 1;
        }
        assert (n2 == 0) : n2;
        return stringBuilder.toString();
    }

    public static int pV(String string) {
        int n2 = 0;
        int n3 = string.length();
        int n4 = 0;
        while (n4 < n3) {
            String string2;
            int n5;
            int n6 = string.indexOf(43, n4);
            if (n6 == -1) {
                n6 = n3;
            }
            if ((n5 = jym.pW(string2 = string.substring(n4, n6))) == -1) {
                return -1;
            }
            int n7 = 1 << n5;
            if ((n2 & n7) != 0) {
                // empty if block
            }
            n2 |= n7;
            n4 = n6 + 1;
        }
        return n2;
    }

    private static int pW(String string) {
        for (int i2 = 0; i2 < jVI.length; ++i2) {
            if (!jVI[i2].equals(string)) continue;
            return i2;
        }
        return -1;
    }
}

