// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public enum SFSkillConstants$BlockingTypes {
    BLOCK_ALL_SKILLS_AND_ROTATION,
    BLOCK_ALL_SKILLS_AND_ROTATION_EXCEPT_FIRE_CANNON,
    BLOCK_ALL_SKILLS_EXCEPT_ROTATION_FIRE_SHOCK_CHARGE,
    BLOCK_ALL_SKILLS_AND_ROTATION_EXCEPT_MOVEMENT_SKILLS,
    BLOCK_ALL_SKILLS_EXCEPT_MOVEMENT_SKILLS,
    BLOCK_ALL_SKILLS_EXCEPT_ROTATION,
    BLOCK_NOTHING,
    BLOCK_ONLY_ITSELF;


    public static boolean canExistOnlyOne(SFSkillConstants$BlockingTypes sFSkillConstants$BlockingTypes) {
        if (sFSkillConstants$BlockingTypes == null) {
            dkh.c(5, "BlockingTypes", "canExistOnlyOne() BlockingType is null.");
            return false;
        }
        switch (sFSkillConstants$BlockingTypes) {
            case BLOCK_ALL_SKILLS_AND_ROTATION: 
            case BLOCK_ALL_SKILLS_AND_ROTATION_EXCEPT_FIRE_CANNON: 
            case BLOCK_ALL_SKILLS_EXCEPT_ROTATION_FIRE_SHOCK_CHARGE: 
            case BLOCK_ALL_SKILLS_AND_ROTATION_EXCEPT_MOVEMENT_SKILLS: 
            case BLOCK_ALL_SKILLS_EXCEPT_MOVEMENT_SKILLS: 
            case BLOCK_ALL_SKILLS_EXCEPT_ROTATION: {
                return true;
            }
            case BLOCK_NOTHING: 
            case BLOCK_ONLY_ITSELF: {
                return false;
            }
        }
        dkh.c(5, "BlockingTypes", "canExistOnlyOne() Unhandled BlockingType provided: " + (Object)((Object)sFSkillConstants$BlockingTypes));
        return false;
    }

    public static SFSkillConstants$BlockingTypes getBlockingType(String string) {
        if (string == null) {
            dkh.c(5, "BlockingTypes", "getBlockingType() BlockingName is null.");
            return null;
        }
        SFSkillConstants$BlockingTypes[] sFSkillConstants$BlockingTypesArray = SFSkillConstants$BlockingTypes.values();
        int n2 = sFSkillConstants$BlockingTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFSkillConstants$BlockingTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFSkillConstants$BlockingTypesArray[i2];
        }
        dkh.c(5, "BlockingTypes", "getBlockingType() BlockingName '" + string + "' is invalid.");
        return null;
    }
}

