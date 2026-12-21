// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class aid {
    public static final int azG = 1;
    public static final int azH = 2;
    public static final int azI = 3;
    public static final int azJ = 4;
    public static final int azK = 5;
    public static final int azL = 6;
    public static final int azM = 7;
    public static final int azN = 8;
    public static final int azO = 9;
    public static final int azP = 10;
    public static final int azQ = 11;
    public static final int azR = 12;
    public static final int azS = 13;
    public static final int azT = 14;
    public static final int azU = 15;
    private static final String[] azV = new String[]{"Undefined EventType", "Event Object Boosted", "Event Object Damaged", "Event Object Drained", "Event Object Healed", "Event Object Died", "Event Creature Entered GankMode", "Event Creature Ganked", "Event Creature Marked", "Event Creature Revived", "Event Attribute Modifier Added", "Event Attribute Modifier Removed", "Event Attribute Modifier Changed", "Event Attribute Modifier Value Made Permanent", "Event Skill Modifier Added", "Event Skill Modifier Removed"};

    public static int cc(String string) {
        if (string == null) {
            dkh.c(5, "SFEventConstants", "getEventType() EventName is null.");
            return -1;
        }
        for (int i2 = 1; i2 < azV.length; ++i2) {
            if (!azV[i2].equalsIgnoreCase(string)) continue;
            return i2;
        }
        dkh.c(5, "SFEventConstants", "getEventType() EventName '" + string + "' is invalid.");
        return -1;
    }

    public static String dQ(int n2) {
        if (n2 <= 0 || n2 >= azV.length) {
            dkh.c(5, "SFEventConstants", "getEventName() EventType is invalid.");
            return null;
        }
        return azV[n2];
    }

    public static boolean dR(int n2) {
        switch (n2) {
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
        dkh.c(5, "SFEventConstants", "isNotifyEventListeners() Invalid eventtype provided: " + n2);
        assert (false);
        return false;
    }

    private aid() {
    }
}

