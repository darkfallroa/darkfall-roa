// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public enum SFSkillConstants$DynamicAnimationTypes {
    DYNAMIC_ANIMATION_BLOCKING,
    DYNAMIC_ANIMATION_GANK_ATTACK,
    DYNAMIC_ANIMATION_GANK_CHARGE,
    DYNAMIC_ANIMATION_HALBERD,
    DYNAMIC_ANIMATION_KNIVES,
    DYNAMIC_ANIMATION_MELEE_POWER,
    DYNAMIC_ANIMATION_MOUNT_ATTACK,
    DYNAMIC_ANIMATION_SINGLEHAND,
    DYNAMIC_ANIMATION_TWO_HANDED,
    DYNAMIC_ANIMATION_WHIRLWIND;


    public static SFSkillConstants$DynamicAnimationTypes getDynamicAnimationType(String string) {
        if (string == null) {
            dkh.c(5, "DynamicAnimationTypes", "getDynamicAnimationType() DynamicAnimationName is null.");
            return null;
        }
        SFSkillConstants$DynamicAnimationTypes[] sFSkillConstants$DynamicAnimationTypesArray = SFSkillConstants$DynamicAnimationTypes.values();
        int n2 = sFSkillConstants$DynamicAnimationTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFSkillConstants$DynamicAnimationTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFSkillConstants$DynamicAnimationTypesArray[i2];
        }
        dkh.c(5, "DynamicAnimationTypes", "getDynamicAnimationType() DynamicAnimationName '" + string + "' is invalid.");
        return null;
    }
}

