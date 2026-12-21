// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class iuh {
    public static final int jhQ = 1;
    public static final int jhR = 2;
    public static final int jhS = 3;
    public static final int jhT = 100;
    public static final int jhU = 100;
    public static final int jhV = 100;
    public static final int jhW = 1000;
    public static final int jhX = 500;
    public static final int jhY = 1000;
    private static final String[] jhZ = new String[]{"Undefined MissileState", "MissileState Impact", "MissileState Max Distance Travelled", "MissileState Missile Fired"};

    public static int op(String string) {
        if (string == null) {
            dkh.c(5, "SFMissileConstants", "getMissileState() MissileStateName is null.");
            return -1;
        }
        int n2 = jhZ.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!jhZ[i2].equalsIgnoreCase(string)) continue;
            return i2;
        }
        dkh.c(5, "SFMissileConstants", "getMissileState() MissileStateName '" + string + "' is invalid.");
        return -1;
    }

    public static String DT(int n2) {
        if (n2 <= 0 || n2 >= jhZ.length) {
            dkh.c(5, "SFMissileConstants", "getMissileStateName() MissileState " + n2 + " is invalid.");
            return null;
        }
        return jhZ[n2];
    }

    private iuh() {
    }
}

