// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public enum SFSkillPowerConstants$RadiusTypes {
    SMALL,
    MEDIUM,
    LARGE,
    HUGE;


    public static SFSkillPowerConstants$RadiusTypes getRadiusType(int n2) {
        SFSkillPowerConstants$RadiusTypes[] sFSkillPowerConstants$RadiusTypesArray = SFSkillPowerConstants$RadiusTypes.values();
        if (n2 < 0 || n2 >= sFSkillPowerConstants$RadiusTypesArray.length) {
            dkh.c(5, "RadiusTypes", "getRadiusType() Ordinal is invalid.");
            return null;
        }
        return sFSkillPowerConstants$RadiusTypesArray[n2];
    }

    public static SFSkillPowerConstants$RadiusTypes getRadiusType(String string) {
        if (string == null) {
            dkh.c(5, "RadiusTypes", "getRadiusType() RadiusName is null.");
            return null;
        }
        SFSkillPowerConstants$RadiusTypes[] sFSkillPowerConstants$RadiusTypesArray = SFSkillPowerConstants$RadiusTypes.values();
        int n2 = sFSkillPowerConstants$RadiusTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFSkillPowerConstants$RadiusTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFSkillPowerConstants$RadiusTypesArray[i2];
        }
        dkh.c(5, "RadiusTypes", "getRadiusType() RadiusName '" + string + "' is invalid.");
        return null;
    }
}

