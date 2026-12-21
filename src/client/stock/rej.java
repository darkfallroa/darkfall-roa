// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rej {
    private rej() {
    }

    public static boolean amq(int n, int n2) {
        if (n < 0) {
            return false;
        }
        int n3 = 50000 + n * 10000;
        int n4 = n3 + 10000;
        return n2 >= n3 && n2 < n4;
    }

    public static boolean aab(boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        if (!bl && !bl2) {
            return false;
        }
        if (!bl3) {
            return false;
        }
        return !bl4;
    }

    public static boolean aac(boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        if (bl3) {
            return false;
        }
        if (!bl) {
            return true;
        }
        return bl2 && bl4;
    }

    public static boolean abc(boolean bl, boolean bl2) {
        return !bl && !bl2;
    }

    public static boolean abd(boolean bl, boolean bl2) {
        return bl && !bl2;
    }

    public static boolean aaa(boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6) {
        return !bl && bl2 && !bl3 && bl4 && !bl5 && !bl6;
    }

    public static int[] cig(String string) {
        if (string == null) {
            return new int[0];
        }
        String[] stringArray = string.split(",");
        int[] nArray = new int[stringArray.length];
        int n = 0;
        for (int i = 0; i < stringArray.length; ++i) {
            int n2;
            String string2 = stringArray[i].trim();
            if (string2.length() == 0) continue;
            try {
                n2 = Integer.parseInt(string2);
            }
            catch (NumberFormatException numberFormatException) {
                continue;
            }
            if (n2 <= 0) continue;
            nArray[n++] = n2;
        }
        int[] nArray2 = new int[n];
        System.arraycopy(nArray, 0, nArray2, 0, n);
        return nArray2;
    }
}

