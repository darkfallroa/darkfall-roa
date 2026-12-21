// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bqh {
    public static final int mgb = 1;
    public static final int mgc = 2;
    public static final int mgd = 3;
    public static final int mge = 4;
    public static final int mgf = 5;
    public static final int mgg = 6;
    public static final int mgh = 7;
    public static final int mgi = 8;
    public static final int mgj = 9;
    public static final int mgk = 10;
    public static final int mgl = 11;
    private static String[] mgm = new String[]{"Undefined Controller", "Controller Walk", "Controller Horse", "Controller Swim", "Controller Boat", "Controller Ladder", "Controller Animation Stream", "Controller Dragon", "Controller External Object", "Controller Remove External Object", "Controller Mount Swim", "Controller Tank"};
    public static final int mgn = 0;
    public static final int mgo = 1;
    public static final int mgp = 2;
    public static final int mgq = 3;
    public static final int mgr = 4;
    public static final int mgs = 5;

    public static int aki(String string) {
        if (string == null) {
            nhv.aav(5, "SFControllerTypes", "getControllerType() ControllerName is null.");
            return -1;
        }
        for (int i = 0; i < mgm.length; ++i) {
            if (!mgm[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        nhv.aav(5, "SFControllerTypes", "getControllerType() ControllerName '" + string + "' is invalid.");
        return -1;
    }

    public static String axe(int n) {
        if (n < 0 || n >= mgm.length) {
            nhv.aav(5, "SFControllerTypes", "getControllerName() ControllerType is invalid.");
            return null;
        }
        return mgm[n];
    }

    private bqh() {
    }
}

