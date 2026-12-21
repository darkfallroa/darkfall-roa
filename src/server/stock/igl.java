// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class igl {
    public static final int iQo = 1;
    public static final int iQp = 2;
    public static final int iQq = 3;
    public static final int iQr = 4;
    public static final int iQs = 5;
    public static final int iQt = 6;
    public static final int iQu = 7;
    public static final int iQv = 8;
    public static final int iQw = 9;
    public static final int iQx = 10;
    public static final int iQy = 11;
    private static String[] iQz = new String[]{"Undefined Controller", "Controller Walk", "Controller Horse", "Controller Swim", "Controller Boat", "Controller Ladder", "Controller Animation Stream", "Controller Dragon", "Controller External Object", "Controller Remove External Object", "Controller Mount Swim", "Controller Tank"};
    public static final int iQA = 0;
    public static final int aan = 1;
    public static final int aao = 2;
    public static final int iQB = 3;
    public static final int aap = 4;
    public static final int hva = 5;

    public static int nx(String string) {
        if (string == null) {
            dkh.c(5, "SFControllerTypes", "getControllerType() ControllerName is null.");
            return -1;
        }
        for (int i2 = 0; i2 < iQz.length; ++i2) {
            if (!iQz[i2].equalsIgnoreCase(string)) continue;
            return i2;
        }
        dkh.c(5, "SFControllerTypes", "getControllerType() ControllerName '" + string + "' is invalid.");
        return -1;
    }

    public static String Cm(int n2) {
        if (n2 < 0 || n2 >= iQz.length) {
            dkh.c(5, "SFControllerTypes", "getControllerName() ControllerType is invalid.");
            return null;
        }
        return iQz[n2];
    }

    private igl() {
    }
}

