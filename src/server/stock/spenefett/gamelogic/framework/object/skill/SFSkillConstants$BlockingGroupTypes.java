// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public enum SFSkillConstants$BlockingGroupTypes {
    BLOCK_ONLY_SELF,
    BLOCK_AOESPELLS,
    BLOCK_MELEEPOWERS,
    BLOCK_POWERSPELLS,
    BLOCK_SPECIAL_MOVEMENT,
    BLOCK_SPELLS_FOR_SKILLEXTENSIONS,
    BLOCK_WHIRLWIND,
    BLOCK_RAYSPELLS;


    public static SFSkillConstants$BlockingGroupTypes getBlockingGroupType(int n2) {
        SFSkillConstants$BlockingGroupTypes[] sFSkillConstants$BlockingGroupTypesArray = (SFSkillConstants$BlockingGroupTypes[])SFSkillConstants$BlockingGroupTypes.class.getEnumConstants();
        if (n2 < 0 || n2 >= sFSkillConstants$BlockingGroupTypesArray.length) {
            dkh.c(5, "BlockingGroupTypes", "getBlockingGroupType() Ordinal is invalid.");
            return null;
        }
        return sFSkillConstants$BlockingGroupTypesArray[n2];
    }

    public static SFSkillConstants$BlockingGroupTypes getBlockingGroupType(String string) {
        if (string == null) {
            dkh.c(5, "BlockingGroupTypes", "getBlockingGroupType() BlockingGroupName is null.");
            return null;
        }
        SFSkillConstants$BlockingGroupTypes[] sFSkillConstants$BlockingGroupTypesArray = SFSkillConstants$BlockingGroupTypes.values();
        int n2 = sFSkillConstants$BlockingGroupTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFSkillConstants$BlockingGroupTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFSkillConstants$BlockingGroupTypesArray[i2];
        }
        dkh.c(5, "BlockingGroupTypes", "getBlockingGroupType() BlockingGroupName '" + string + "' is invalid.");
        return null;
    }
}

