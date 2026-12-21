// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ckt {
    public static final int pvl = 1;
    public static final int pvm = 2;
    public static final int pvn = 3;
    public static final int pvo = 100;
    public static final int pvp = 100;
    public static final int pvq = 100;
    public static final int pvr = 1000;
    public static final int pvs = 500;
    public static final int pvt = 1000;
    private static final String[] pvu = new String[]{"Undefined MissileState", "MissileState Impact", "MissileState Max Distance Travelled", "MissileState Missile Fired"};

    public static int anf(String string) {
        if (string == null) {
            nhv.aav(5, "SFMissileConstants", "getMissileState() MissileStateName is null.");
            return -1;
        }
        int n = pvu.length;
        for (int i = 0; i < n; ++i) {
            if (!pvu[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        nhv.aav(5, "SFMissileConstants", "getMissileState() MissileStateName '" + string + "' is invalid.");
        return -1;
    }

    public static String bes(int n) {
        if (n <= 0 || n >= pvu.length) {
            nhv.aav(5, "SFMissileConstants", "getMissileStateName() MissileState " + n + " is invalid.");
            return null;
        }
        return pvu[n];
    }

    private ckt() {
    }
}

