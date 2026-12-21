// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public enum SFSkillConstants$AnimationInfoTypes {
    ANIMATIONINFO_DYNAMIC,
    ANIMATIONINFO_SIMPLE;


    public static SFSkillConstants$AnimationInfoTypes getAnimationInfoType(String string) {
        if (string == null) {
            dkh.c(5, "AnimationInfoTypes", "getAnimationInfoType() AnimationInfoName is null.");
            return null;
        }
        SFSkillConstants$AnimationInfoTypes[] sFSkillConstants$AnimationInfoTypesArray = (SFSkillConstants$AnimationInfoTypes[])SFSkillConstants$AnimationInfoTypes.class.getEnumConstants();
        int n2 = sFSkillConstants$AnimationInfoTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFSkillConstants$AnimationInfoTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFSkillConstants$AnimationInfoTypesArray[i2];
        }
        dkh.c(5, "AnimationInfoTypes", "getAnimationInfoType() AnimationInfoName '" + string + "' is invalid.");
        return null;
    }
}

