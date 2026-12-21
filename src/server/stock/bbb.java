// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bbb {
    public static final int bux = 1;
    public static final int buy = 2;
    private static final String[] buz = new String[]{"Undefined GunType", "Gun BFG", "Gun Mortar"};
    public static final int[] buA = new int[]{1360, 9472, 9536, 9520};

    public static int dq(String string) {
        if (string == null) {
            return -1;
        }
        for (int i2 = 0; i2 < buz.length; ++i2) {
            if (!buz[i2].equalsIgnoreCase(string)) continue;
            return i2;
        }
        return -1;
    }

    public static String gL(int n2) {
        if (n2 <= 0 || n2 >= buz.length) {
            return null;
        }
        return buz[n2];
    }

    private bbb() {
    }
}

