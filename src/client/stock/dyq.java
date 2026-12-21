// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dyq {
    public static final int aaoh = 1;
    public static final int aaoi = 2;
    public static final int aaoj = 3;
    public static final int aaok = 4;
    public static final int aaol = 5;
    public static final int aaom = 6;
    public static final int aaon = 7;
    public static final int aaoo = 8;
    public static final int aaop = 9;
    public static final int aaoq = 10;
    public static final int aaor = 11;
    private static final String[] aaos = new String[]{"Undefined ValueType", "Value Bitmask Multiselection", "Value Boolean", "Value Double", "Value Enumeration", "Value Float", "Value Integer", "Value Long", "Value SFColorRGBA", "Value SFVector3", "Value String", "Value SFVector2"};
    public static final int aaot = 1;
    public static final int aaou = 2;
    public static final int aaov = 3;
    public static final int aaow = 4;
    private static final String[] aaox = new String[]{"Undefined ConstraintType", "Constraint None", "Constraint Greater Or Equal to 0", "Constraint Greater Than 0", "Constraint Not Null"};

    public static int asy(String string) {
        if (string == null) {
            return -1;
        }
        for (int i = 0; i < aaos.length; ++i) {
            if (!aaos[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        return -1;
    }

    public static String cgn(int n) {
        if (n <= 0 || n >= aaos.length) {
            return null;
        }
        return aaos[n];
    }

    public static int asz(String string) {
        if (string == null) {
            return -1;
        }
        for (int i = 0; i < aaox.length; ++i) {
            if (!aaox[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        return -1;
    }

    public static String cgo(int n) {
        if (n <= 0 || n >= aaox.length) {
            return null;
        }
        return aaox[n];
    }

    public static String[] ket() {
        String[] stringArray = new String[aaox.length - 1];
        for (int i = 0; i < stringArray.length; ++i) {
            stringArray[i] = aaox[i + 1];
        }
        return stringArray;
    }

    private dyq() {
    }
}

