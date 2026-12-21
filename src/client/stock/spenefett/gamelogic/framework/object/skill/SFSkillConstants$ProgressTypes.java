// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public final class SFSkillConstants$ProgressTypes
extends Enum {
    public static final /* enum */ SFSkillConstants$ProgressTypes PROGRESS_BREATH = new SFSkillConstants$ProgressTypes("PROGRESS_BREATH", 0);
    public static final /* enum */ SFSkillConstants$ProgressTypes PROGRESS_INVENTORY_ATTACH = new SFSkillConstants$ProgressTypes("PROGRESS_INVENTORY_ATTACH", 1);
    public static final /* enum */ SFSkillConstants$ProgressTypes PROGRESS_INVENTORY_DETACH = new SFSkillConstants$ProgressTypes("PROGRESS_INVENTORY_DETACH", 2);
    public static final /* enum */ SFSkillConstants$ProgressTypes PROGRESS_RESPAWN = new SFSkillConstants$ProgressTypes("PROGRESS_RESPAWN", 3);
    public static final /* enum */ SFSkillConstants$ProgressTypes PROGRESS_SKILL = new SFSkillConstants$ProgressTypes("PROGRESS_SKILL", 4);
    public static final /* enum */ SFSkillConstants$ProgressTypes PROGRESS_CRAFTING_SKILL = new SFSkillConstants$ProgressTypes("PROGRESS_CRAFTING_SKILL", 5);
    public static final /* enum */ SFSkillConstants$ProgressTypes PROGRESS_SKILL_RESTART = new SFSkillConstants$ProgressTypes("PROGRESS_SKILL_RESTART", 6);
    public static final /* enum */ SFSkillConstants$ProgressTypes PROGRESS_INVENTORY_USEKEY = new SFSkillConstants$ProgressTypes("PROGRESS_INVENTORY_USEKEY", 7);
    public static final /* enum */ SFSkillConstants$ProgressTypes PROGRESS_PURIFICATION = new SFSkillConstants$ProgressTypes("PROGRESS_PURIFICATION", 8);
    public static final /* enum */ SFSkillConstants$ProgressTypes PROGRESS_PLATFORM = new SFSkillConstants$ProgressTypes("PROGRESS_PLATFORM", 9);
    private static final /* synthetic */ SFSkillConstants$ProgressTypes[] wra;

    public static SFSkillConstants$ProgressTypes[] values() {
        return (SFSkillConstants$ProgressTypes[])wra.clone();
    }

    public static SFSkillConstants$ProgressTypes valueOf(String string) {
        return Enum.valueOf(SFSkillConstants$ProgressTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSkillConstants$ProgressTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static boolean canExistOnlyOne(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes) {
        if (sFSkillConstants$ProgressTypes == null) {
            nhv.aav(5, "ProgressTypes", "canExistOnlyOne() ProgressType is null.");
            return false;
        }
        switch (sFSkillConstants$ProgressTypes.ordinal()) {
            case 0: 
            case 3: 
            case 4: 
            case 5: 
            case 8: {
                return true;
            }
            case 6: {
                return false;
            }
        }
        nhv.aav(5, "ProgressTypes", "canExistOnlyOne() Unhandled ProgressType provided: " + String.valueOf((Object)sFSkillConstants$ProgressTypes));
        return false;
    }

    public static SFSkillConstants$ProgressTypes getProgressType(String string) {
        if (string == null) {
            nhv.aav(5, "ProgressTypes", "getProgressType() ProgressName is null.");
            return null;
        }
        SFSkillConstants$ProgressTypes[] sFSkillConstants$ProgressTypesArray = SFSkillConstants$ProgressTypes.values();
        int n = sFSkillConstants$ProgressTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFSkillConstants$ProgressTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFSkillConstants$ProgressTypesArray[i];
        }
        nhv.aav(5, "ProgressTypes", "getProgressType() ProgressName '" + string + "' is invalid.");
        return null;
    }

    public static SFSkillConstants$ProgressTypes getProgressTypeFromMessage(int n) {
        switch (n) {
            case 0: {
                return PROGRESS_BREATH;
            }
            case 3: {
                return PROGRESS_RESPAWN;
            }
            case 5: {
                return PROGRESS_SKILL;
            }
            case 8: {
                return PROGRESS_CRAFTING_SKILL;
            }
            case 4: {
                return PROGRESS_SKILL_RESTART;
            }
            case 7: {
                return PROGRESS_PURIFICATION;
            }
        }
        nhv.aav(5, "ProgressTypes", "getProgressTypeFromMessage() Ordinal '" + n + "' is invalid.");
        return null;
    }

    public static int getProgressTypeToMessage(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes) {
        if (sFSkillConstants$ProgressTypes == null) {
            nhv.aav(5, "ProgressTypes", "getProgressTypeToMessage() ProgressType is null.");
            return -1;
        }
        switch (sFSkillConstants$ProgressTypes.ordinal()) {
            case 0: {
                return 0;
            }
            case 1: {
                return 1;
            }
            case 2: {
                return 2;
            }
            case 7: {
                return 6;
            }
            case 3: {
                return 3;
            }
            case 4: {
                return 5;
            }
            case 5: {
                return 8;
            }
            case 6: {
                return 4;
            }
            case 8: {
                return 7;
            }
        }
        nhv.aav(5, "ProgressTypes", "getProgressTypeToMessage() ProgressType '" + String.valueOf((Object)sFSkillConstants$ProgressTypes) + "' is invalid.");
        return -1;
    }

    private static /* synthetic */ SFSkillConstants$ProgressTypes[] ipq() {
        return new SFSkillConstants$ProgressTypes[]{PROGRESS_BREATH, PROGRESS_INVENTORY_ATTACH, PROGRESS_INVENTORY_DETACH, PROGRESS_RESPAWN, PROGRESS_SKILL, PROGRESS_CRAFTING_SKILL, PROGRESS_SKILL_RESTART, PROGRESS_INVENTORY_USEKEY, PROGRESS_PURIFICATION, PROGRESS_PLATFORM};
    }

    static {
        wra = SFSkillConstants$ProgressTypes.ipq();
    }
}

