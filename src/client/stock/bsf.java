// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bsf {
    public static final int msb = 1;
    public static final int msc = 2;
    public static final int msd = 3;
    public static final int mse = 4;
    public static final int msf = 5;
    public static final int msg = 6;
    public static final int msh = 7;
    public static final int msi = 8;
    public static final int msj = 9;
    public static final int msk = 10;
    public static final int msl = 11;
    public static final int msm = 12;
    public static final int msn = 13;
    public static final int mso = 14;
    public static final int msp = 15;
    public static final int msq = 16;
    public static final int msr = 17;
    public static final int clwy = 18;
    public static final int clwz = 19;
    private static final String[] mss = new String[]{"Undefined EventType", "Event Object Boosted", "Event Object Damaged", "Event Object Drained", "Event Object Healed", "Event Object Died", "Event Creature Entered GankMode", "Event Creature Ganked", "Event Creature Marked", "Event Creature Revived", "Event Attribute Modifier Added", "Event Attribute Modifier Removed", "Event Attribute Modifier Changed", "Event Attribute Modifier Value Made Permanent", "Event Skill Modifier Added", "Event Skill Modifier Removed", "Event Object Spawn Selection", "Event Object Died in Water", "Event Mastery Heal Refused", "Event Mastery Sanctuary Started"};

    public static int akl(String string) {
        if (string == null) {
            nhv.aav(5, "SFEventConstants", "getEventType() EventName is null.");
            return -1;
        }
        for (int i = 1; i < mss.length; ++i) {
            if (!mss[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        nhv.aav(5, "SFEventConstants", "getEventType() EventName '" + string + "' is invalid.");
        return -1;
    }

    public static String amb(int n) {
        if (n <= 0 || n >= mss.length) {
            nhv.aav(5, "SFEventConstants", "getEventName() EventType is invalid.");
            return null;
        }
        return mss[n];
    }

    public static boolean ayc(int n) {
        switch (n) {
            case 10: 
            case 12: {
                return true;
            }
            case 11: 
            case 13: 
            case 14: 
            case 15: {
                return false;
            }
        }
        nhv.aav(5, "SFEventConstants", "isNotifyEventListeners() Invalid eventtype provided: " + n);
        assert (false);
        return false;
    }

    private bsf() {
    }
}

