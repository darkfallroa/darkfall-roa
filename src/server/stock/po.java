// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class po {
    public static final int KB = 1;
    public static final int KC = 2;
    public static final int KD = 3;
    public static final int KE = 4;
    private static final String[] KF = new String[]{"Unknown operator", ">=", ">", "<=", "<"};

    public static int aw(String string) {
        if (string == null) {
            dkh.c(5, "SFConstraintTypes", "getOperatorType() OperatorName is null.");
            return -1;
        }
        int n2 = KF.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!KF[i2].equalsIgnoreCase(string)) continue;
            return i2;
        }
        dkh.c(5, "SFConstraintTypes", "getOperatorType() OperatorName '" + string + "' is invalid.");
        return -1;
    }

    public static String bI(int n2) {
        if (n2 < 0 || n2 >= KF.length) {
            dkh.c(5, "SFConstraintTypes", "getOperatorName() OperatorType is invalid.");
            return null;
        }
        return KF[n2];
    }

    private po() {
    }
}

