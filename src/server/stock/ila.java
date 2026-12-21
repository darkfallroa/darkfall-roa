// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ila {
    public static final int iVr = 1;
    public static final int iVs = 2;
    public static final int iVt = 3;
    public static final String[] iVu = new String[]{"UNKNOWN", "GUN_MISSILE", "GUN_LINE", "GUN_FLAMETHROWER"};

    private ila() {
    }

    public static int dq(String string) {
        if (string == null) {
            return -1;
        }
        for (int i2 = 0; i2 < iVu.length; ++i2) {
            if (!iVu[i2].equalsIgnoreCase(string)) continue;
            return i2;
        }
        return -1;
    }

    public static String CY(int n2) {
        if (n2 <= 0 || n2 >= iVu.length) {
            return null;
        }
        return iVu[n2];
    }
}

