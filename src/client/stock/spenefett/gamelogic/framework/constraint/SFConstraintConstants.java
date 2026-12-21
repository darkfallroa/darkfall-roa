// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.constraint;

public class SFConstraintConstants {
    public static final int hcj = 1;
    public static final int hck = 2;
    public static final int hcl = 3;
    public static final int hcm = 4;
    private static final String[] hcn = new String[]{"Unknown operator", ">=", ">", "<=", "<"};

    public static int afb(String string) {
        if (string == null) {
            nhv.aav(5, "SFConstraintTypes", "getOperatorType() OperatorName is null.");
            return -1;
        }
        int n = hcn.length;
        for (int i = 0; i < n; ++i) {
            if (!hcn[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        nhv.aav(5, "SFConstraintTypes", "getOperatorType() OperatorName '" + string + "' is invalid.");
        return -1;
    }

    public static String anq(int n) {
        if (n < 0 || n >= hcn.length) {
            nhv.aav(5, "SFConstraintTypes", "getOperatorName() OperatorType is invalid.");
            return null;
        }
        return hcn[n];
    }

    private SFConstraintConstants() {
    }
}

