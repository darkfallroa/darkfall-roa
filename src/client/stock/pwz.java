// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class pwz {
    public static String[] cbsc = new String[]{"ALT", "CTRL", "SHIFT"};
    public static final int cbsd = 1;
    public static final int cbse = 2;
    public static final int cbsf = 4;
    public static final int cbsg = 3;

    public static String dww(int n) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = 1;
        for (int i = 0; i < cbsc.length; ++i) {
            if ((n & n2) != 0) {
                if (stringBuilder.length() > 0) {
                    stringBuilder.append("+");
                }
                stringBuilder.append(cbsc[i]);
                n &= ~n2;
            }
            n2 <<= 1;
        }
        assert (n == 0) : n;
        return stringBuilder.toString();
    }

    public static int byk(String string) {
        int n = 0;
        int n2 = string.length();
        int n3 = 0;
        while (n3 < n2) {
            String string2;
            int n4;
            int n5 = string.indexOf(43, n3);
            if (n5 == -1) {
                n5 = n2;
            }
            if ((n4 = pwz.byl(string2 = string.substring(n3, n5))) == -1) {
                return -1;
            }
            int n6 = 1 << n4;
            if ((n & n6) != 0) {
                // empty if block
            }
            n |= n6;
            n3 = n5 + 1;
        }
        return n;
    }

    private static int byl(String string) {
        for (int i = 0; i < cbsc.length; ++i) {
            if (!cbsc[i].equals(string)) continue;
            return i;
        }
        return -1;
    }
}

