// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public enum SFSkillConstants$ClientParamTypes {
    NO_PARAMS,
    GUN_POSITIONAL_INFO,
    TARGETING_CONSTRAINT_DATA,
    VIEW_DATA;


    public static SFSkillConstants$ClientParamTypes getClientParamType(String string) {
        if (string == null) {
            dkh.c(5, "ClientParamTypes", "getClientParamType() ClientParamName is null.");
            return null;
        }
        SFSkillConstants$ClientParamTypes[] sFSkillConstants$ClientParamTypesArray = SFSkillConstants$ClientParamTypes.values();
        int n2 = sFSkillConstants$ClientParamTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFSkillConstants$ClientParamTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFSkillConstants$ClientParamTypesArray[i2];
        }
        dkh.c(5, "ClientParamTypes", "getClientParamType() ClientParamName '" + string + "' is invalid.");
        return null;
    }
}

