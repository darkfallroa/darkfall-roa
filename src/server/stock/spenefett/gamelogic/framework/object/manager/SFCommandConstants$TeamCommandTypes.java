// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.manager;

public enum SFCommandConstants$TeamCommandTypes {
    CREATE,
    JOIN,
    LEAVE,
    LIST,
    REMOVE;


    public static SFCommandConstants$TeamCommandTypes getTeamCommandType(int n2) {
        SFCommandConstants$TeamCommandTypes[] sFCommandConstants$TeamCommandTypesArray = SFCommandConstants$TeamCommandTypes.values();
        if (n2 < 0 || n2 >= sFCommandConstants$TeamCommandTypesArray.length) {
            return null;
        }
        return sFCommandConstants$TeamCommandTypesArray[n2];
    }

    public static SFCommandConstants$TeamCommandTypes getTeamCommandType(String string) {
        if (string == null) {
            return null;
        }
        SFCommandConstants$TeamCommandTypes[] sFCommandConstants$TeamCommandTypesArray = SFCommandConstants$TeamCommandTypes.values();
        int n2 = sFCommandConstants$TeamCommandTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFCommandConstants$TeamCommandTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFCommandConstants$TeamCommandTypesArray[i2];
        }
        return null;
    }
}

