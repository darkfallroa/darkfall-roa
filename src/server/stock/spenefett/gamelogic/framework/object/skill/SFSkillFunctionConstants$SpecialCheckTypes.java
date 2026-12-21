// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public enum SFSkillFunctionConstants$SpecialCheckTypes {
    GUN_RELOAD_TIME,
    TOTAL_ENCUMBRANCE,
    UNSPAWN_TIMER_LENGTH,
    WEAPON_MAGNITUDE_MODIFIER;


    public static SFSkillFunctionConstants$SpecialCheckTypes getSpecialCheckType(String string) {
        if (string == null) {
            dkh.c(5, "SpecialCheckTypes", "getSpecialCheckType() SpecialCheckName is null.");
            return null;
        }
        SFSkillFunctionConstants$SpecialCheckTypes[] sFSkillFunctionConstants$SpecialCheckTypesArray = SFSkillFunctionConstants$SpecialCheckTypes.values();
        int n2 = sFSkillFunctionConstants$SpecialCheckTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFSkillFunctionConstants$SpecialCheckTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFSkillFunctionConstants$SpecialCheckTypesArray[i2];
        }
        dkh.c(5, "SpecialCheckTypes", "getSpecialCheckType() SpecialCheckName '" + string + "' is invalid.");
        return null;
    }
}

