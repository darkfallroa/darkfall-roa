// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ddw {
    public static final int uaf = 1;
    public static final int uag = 2;
    private static final String[] uah = new String[]{"Undefined GunType", "Gun BFG", "Gun Mortar"};
    public static final int[] uai = new int[]{1360, 9472, 9536, 9520};

    public static int aph(String string) {
        if (string == null) {
            return -1;
        }
        for (int i = 0; i < uah.length; ++i) {
            if (!uah[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        return -1;
    }

    public static String bqg(int n) {
        if (n <= 0 || n >= uah.length) {
            return null;
        }
        return uah[n];
    }

    private ddw() {
    }
}

