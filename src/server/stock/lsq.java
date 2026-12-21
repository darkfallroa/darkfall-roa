// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class lsq {
    public static final int ltn = 1;
    public static final int lto = 2;
    public static final int ltp = 3;
    public static final int VALUE_ENUMERATION = 4;
    public static final int ltq = 5;
    public static final int ltr = 6;
    public static final int lts = 7;
    public static final int ltt = 8;
    public static final int ltu = 9;
    public static final int ltv = 10;
    public static final int ltw = 11;
    private static final String[] WA = new String[]{"Undefined ValueType", "Value Bitmask Multiselection", "Value Boolean", "Value Double", "Value Enumeration", "Value Float", "Value Integer", "Value Long", "Value SFColorRGBA", "Value SFVector3", "Value String", "Value SFVector2"};
    public static final int ltx = 1;
    public static final int lty = 2;
    public static final int ltz = 3;
    public static final int ltA = 4;
    private static final String[] WB = new String[]{"Undefined ConstraintType", "Constraint None", "Constraint Greater Or Equal to 0", "Constraint Greater Than 0", "Constraint Not Null"};

    public static int se(String string) {
        if (string == null) {
            return -1;
        }
        for (int i2 = 0; i2 < WA.length; ++i2) {
            if (!WA[i2].equalsIgnoreCase(string)) continue;
            return i2;
        }
        return -1;
    }

    public static String LL(int n2) {
        if (n2 <= 0 || n2 >= WA.length) {
            return null;
        }
        return WA[n2];
    }

    public static int sf(String string) {
        if (string == null) {
            return -1;
        }
        for (int i2 = 0; i2 < WB.length; ++i2) {
            if (!WB[i2].equalsIgnoreCase(string)) continue;
            return i2;
        }
        return -1;
    }

    public static String LM(int n2) {
        if (n2 <= 0 || n2 >= WB.length) {
            return null;
        }
        return WB[n2];
    }

    public static String[] cqH() {
        String[] stringArray = new String[WB.length - 1];
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            stringArray[i2] = WB[i2 + 1];
        }
        return stringArray;
    }

    private lsq() {
    }
}

