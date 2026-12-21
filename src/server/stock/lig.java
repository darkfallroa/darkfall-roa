// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class lig {
    public static final int lkr = 1;
    public static final int lks = 2;
    public static final int lkt = 3;
    private static final String[] lku = new String[]{"Undefined ResistanceInfoName", "Resistance Duration", "Resistance Equal", "Resistance Magnitude"};
    public int lkv = 0;
    public int AttributeType = 0;
    public float akd = 0.0f;
    public float erV = 0.0f;

    public static int rE(String string) {
        if (string == null) {
            return -1;
        }
        int n2 = lku.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!lku[i2].equalsIgnoreCase(string)) continue;
            return i2;
        }
        return -1;
    }

    public String clZ() {
        if (this.lkv < 0 || this.lkv >= lku.length) {
            return null;
        }
        return lku[this.lkv];
    }
}

