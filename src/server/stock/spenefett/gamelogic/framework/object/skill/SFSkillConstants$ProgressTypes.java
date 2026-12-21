// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public enum SFSkillConstants$ProgressTypes {
    PROGRESS_BREATH,
    PROGRESS_INVENTORY_ATTACH,
    PROGRESS_INVENTORY_DETACH,
    PROGRESS_RESPAWN,
    PROGRESS_SKILL,
    PROGRESS_SKILL_RESTART,
    PROGRESS_INVENTORY_USEKEY,
    PROGRESS_PURIFICATION;


    public static boolean canExistOnlyOne(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes) {
        if (sFSkillConstants$ProgressTypes == null) {
            dkh.c(5, "ProgressTypes", "canExistOnlyOne() ProgressType is null.");
            return false;
        }
        switch (sFSkillConstants$ProgressTypes) {
            case PROGRESS_BREATH: 
            case PROGRESS_RESPAWN: 
            case PROGRESS_SKILL: 
            case PROGRESS_PURIFICATION: {
                return true;
            }
            case PROGRESS_SKILL_RESTART: {
                return false;
            }
        }
        dkh.c(5, "ProgressTypes", "canExistOnlyOne() Unhandled ProgressType provided: " + (Object)((Object)sFSkillConstants$ProgressTypes));
        return false;
    }

    public static SFSkillConstants$ProgressTypes getProgressType(String string) {
        if (string == null) {
            dkh.c(5, "ProgressTypes", "getProgressType() ProgressName is null.");
            return null;
        }
        SFSkillConstants$ProgressTypes[] sFSkillConstants$ProgressTypesArray = SFSkillConstants$ProgressTypes.values();
        int n2 = sFSkillConstants$ProgressTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFSkillConstants$ProgressTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFSkillConstants$ProgressTypesArray[i2];
        }
        dkh.c(5, "ProgressTypes", "getProgressType() ProgressName '" + string + "' is invalid.");
        return null;
    }

    public static SFSkillConstants$ProgressTypes getProgressTypeFromMessage(int n2) {
        switch (n2) {
            case 0: {
                return PROGRESS_BREATH;
            }
            case 3: {
                return PROGRESS_RESPAWN;
            }
            case 5: {
                return PROGRESS_SKILL;
            }
            case 4: {
                return PROGRESS_SKILL_RESTART;
            }
            case 7: {
                return PROGRESS_PURIFICATION;
            }
        }
        dkh.c(5, "ProgressTypes", "getProgressTypeFromMessage() Ordinal '" + n2 + "' is invalid.");
        return null;
    }

    public static int getProgressTypeToMessage(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes) {
        if (sFSkillConstants$ProgressTypes == null) {
            dkh.c(5, "ProgressTypes", "getProgressTypeToMessage() ProgressType is null.");
            return -1;
        }
        switch (sFSkillConstants$ProgressTypes) {
            case PROGRESS_BREATH: {
                return 0;
            }
            case PROGRESS_INVENTORY_ATTACH: {
                return 1;
            }
            case PROGRESS_INVENTORY_DETACH: {
                return 2;
            }
            case PROGRESS_INVENTORY_USEKEY: {
                return 6;
            }
            case PROGRESS_RESPAWN: {
                return 3;
            }
            case PROGRESS_SKILL: {
                return 5;
            }
            case PROGRESS_SKILL_RESTART: {
                return 4;
            }
            case PROGRESS_PURIFICATION: {
                return 7;
            }
        }
        dkh.c(5, "ProgressTypes", "getProgressTypeToMessage() ProgressType '" + (Object)((Object)sFSkillConstants$ProgressTypes) + "' is invalid.");
        return -1;
    }
}

