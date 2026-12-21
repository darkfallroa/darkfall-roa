// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public final class SFSkillConstants$AnimationInfoTypes
extends Enum {
    public static final /* enum */ SFSkillConstants$AnimationInfoTypes ANIMATIONINFO_DYNAMIC = new SFSkillConstants$AnimationInfoTypes("ANIMATIONINFO_DYNAMIC", 0);
    public static final /* enum */ SFSkillConstants$AnimationInfoTypes ANIMATIONINFO_SIMPLE = new SFSkillConstants$AnimationInfoTypes("ANIMATIONINFO_SIMPLE", 1);
    private static final /* synthetic */ SFSkillConstants$AnimationInfoTypes[] wqp;

    public static SFSkillConstants$AnimationInfoTypes[] values() {
        return (SFSkillConstants$AnimationInfoTypes[])wqp.clone();
    }

    public static SFSkillConstants$AnimationInfoTypes valueOf(String string) {
        return Enum.valueOf(SFSkillConstants$AnimationInfoTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSkillConstants$AnimationInfoTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFSkillConstants$AnimationInfoTypes getAnimationInfoType(String string) {
        if (string == null) {
            nhv.aav(5, "AnimationInfoTypes", "getAnimationInfoType() AnimationInfoName is null.");
            return null;
        }
        SFSkillConstants$AnimationInfoTypes[] sFSkillConstants$AnimationInfoTypesArray = (SFSkillConstants$AnimationInfoTypes[])SFSkillConstants$AnimationInfoTypes.class.getEnumConstants();
        int n = sFSkillConstants$AnimationInfoTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFSkillConstants$AnimationInfoTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFSkillConstants$AnimationInfoTypesArray[i];
        }
        nhv.aav(5, "AnimationInfoTypes", "getAnimationInfoType() AnimationInfoName '" + string + "' is invalid.");
        return null;
    }

    private static /* synthetic */ SFSkillConstants$AnimationInfoTypes[] ipg() {
        return new SFSkillConstants$AnimationInfoTypes[]{ANIMATIONINFO_DYNAMIC, ANIMATIONINFO_SIMPLE};
    }

    static {
        wqp = SFSkillConstants$AnimationInfoTypes.ipg();
    }
}

