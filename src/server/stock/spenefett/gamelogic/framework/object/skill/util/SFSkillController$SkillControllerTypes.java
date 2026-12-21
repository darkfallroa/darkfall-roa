// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill.util;

public enum SFSkillController$SkillControllerTypes {
    SKILLCONTROLLER_CHARGING,
    SKILLCONTROLLER_SIMPLE;


    public static SFSkillController$SkillControllerTypes getSkillControllerType(String string) {
        if (string == null) {
            return null;
        }
        SFSkillController$SkillControllerTypes[] sFSkillController$SkillControllerTypesArray = SFSkillController$SkillControllerTypes.values();
        for (int i2 = 0; i2 < sFSkillController$SkillControllerTypesArray.length; ++i2) {
            if (!sFSkillController$SkillControllerTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFSkillController$SkillControllerTypesArray[i2];
        }
        return null;
    }
}

