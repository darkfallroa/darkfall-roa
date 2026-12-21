// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cyo {
    public static final int sql = 1;
    public static final int sqm = 2;
    public static final int sqn = 3;
    public static final int sqo = 4;
    public static final String[] sqp = new String[]{"UNKNOWN", "GUN_MISSILE", "GUN_LINE", "GUN_FLAMETHROWER", "GUN_MISSILE_EXPENSIVE"};

    private cyo() {
    }

    public static int aph(String string) {
        if (string == null) {
            return -1;
        }
        for (int i = 0; i < sqp.length; ++i) {
            if (!sqp[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        return -1;
    }

    public static String bma(int n) {
        if (n <= 0 || n >= sqp.length) {
            return null;
        }
        return sqp[n];
    }
}

