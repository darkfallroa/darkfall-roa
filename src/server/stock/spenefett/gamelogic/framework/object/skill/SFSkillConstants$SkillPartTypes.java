// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public enum SFSkillConstants$SkillPartTypes {
    SKILLPART_NONE,
    SKILLPART_CHARGING,
    SKILLPART_PRE_ATTACK,
    SKILLPART_ATTACK,
    SKILLPART_PERFORMING,
    SKILLPART_POST_ATTACK,
    SKILLPART_BLOCKING_RESTART,
    SKILLPART_FUNCTION_COMPLETED,
    SKILLPART_SKILL_SUCCEEDED,
    SKILLPART_SKILL_FAILED,
    SKILLPART_TARGETOBJECT_ANY_FOUND,
    SKILLPART_TARGETOBJECT_PHYSICALOBJECT_FOUND,
    SKILLPART_TARGETOBJECT_NOT_FOUND;


    public static SFSkillConstants$SkillPartTypes getSkillPartType(String string) {
        if (string == null) {
            dkh.c(5, "SkillPartTypes", "getSkillPartType() SkillPartName is null.");
            return null;
        }
        SFSkillConstants$SkillPartTypes[] sFSkillConstants$SkillPartTypesArray = SFSkillConstants$SkillPartTypes.values();
        int n2 = sFSkillConstants$SkillPartTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFSkillConstants$SkillPartTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFSkillConstants$SkillPartTypesArray[i2];
        }
        dkh.c(5, "SkillPartTypes", "getSkillPartType() SkillPartName '" + string + "' is invalid.");
        return null;
    }
}

