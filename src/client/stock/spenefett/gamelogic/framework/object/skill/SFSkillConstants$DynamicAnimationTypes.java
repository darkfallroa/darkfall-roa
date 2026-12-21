// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public final class SFSkillConstants$DynamicAnimationTypes
extends Enum {
    public static final /* enum */ SFSkillConstants$DynamicAnimationTypes DYNAMIC_ANIMATION_BLOCKING = new SFSkillConstants$DynamicAnimationTypes("DYNAMIC_ANIMATION_BLOCKING", 0);
    public static final /* enum */ SFSkillConstants$DynamicAnimationTypes DYNAMIC_ANIMATION_GANK_ATTACK = new SFSkillConstants$DynamicAnimationTypes("DYNAMIC_ANIMATION_GANK_ATTACK", 1);
    public static final /* enum */ SFSkillConstants$DynamicAnimationTypes DYNAMIC_ANIMATION_GANK_CHARGE = new SFSkillConstants$DynamicAnimationTypes("DYNAMIC_ANIMATION_GANK_CHARGE", 2);
    public static final /* enum */ SFSkillConstants$DynamicAnimationTypes DYNAMIC_ANIMATION_HALBERD = new SFSkillConstants$DynamicAnimationTypes("DYNAMIC_ANIMATION_HALBERD", 3);
    public static final /* enum */ SFSkillConstants$DynamicAnimationTypes DYNAMIC_ANIMATION_KNIVES = new SFSkillConstants$DynamicAnimationTypes("DYNAMIC_ANIMATION_KNIVES", 4);
    public static final /* enum */ SFSkillConstants$DynamicAnimationTypes DYNAMIC_ANIMATION_MELEE_POWER = new SFSkillConstants$DynamicAnimationTypes("DYNAMIC_ANIMATION_MELEE_POWER", 5);
    public static final /* enum */ SFSkillConstants$DynamicAnimationTypes DYNAMIC_ANIMATION_MOUNT_ATTACK = new SFSkillConstants$DynamicAnimationTypes("DYNAMIC_ANIMATION_MOUNT_ATTACK", 6);
    public static final /* enum */ SFSkillConstants$DynamicAnimationTypes DYNAMIC_ANIMATION_SINGLEHAND = new SFSkillConstants$DynamicAnimationTypes("DYNAMIC_ANIMATION_SINGLEHAND", 7);
    public static final /* enum */ SFSkillConstants$DynamicAnimationTypes DYNAMIC_ANIMATION_TWO_HANDED = new SFSkillConstants$DynamicAnimationTypes("DYNAMIC_ANIMATION_TWO_HANDED", 8);
    public static final /* enum */ SFSkillConstants$DynamicAnimationTypes DYNAMIC_ANIMATION_WHIRLWIND = new SFSkillConstants$DynamicAnimationTypes("DYNAMIC_ANIMATION_WHIRLWIND", 9);
    private static final /* synthetic */ SFSkillConstants$DynamicAnimationTypes[] wqt;

    public static SFSkillConstants$DynamicAnimationTypes[] values() {
        return (SFSkillConstants$DynamicAnimationTypes[])wqt.clone();
    }

    public static SFSkillConstants$DynamicAnimationTypes valueOf(String string) {
        return Enum.valueOf(SFSkillConstants$DynamicAnimationTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSkillConstants$DynamicAnimationTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFSkillConstants$DynamicAnimationTypes getDynamicAnimationType(String string) {
        if (string == null) {
            nhv.aav(5, "DynamicAnimationTypes", "getDynamicAnimationType() DynamicAnimationName is null.");
            return null;
        }
        SFSkillConstants$DynamicAnimationTypes[] sFSkillConstants$DynamicAnimationTypesArray = SFSkillConstants$DynamicAnimationTypes.values();
        int n = sFSkillConstants$DynamicAnimationTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFSkillConstants$DynamicAnimationTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFSkillConstants$DynamicAnimationTypesArray[i];
        }
        nhv.aav(5, "DynamicAnimationTypes", "getDynamicAnimationType() DynamicAnimationName '" + string + "' is invalid.");
        return null;
    }

    private static /* synthetic */ SFSkillConstants$DynamicAnimationTypes[] ipk() {
        return new SFSkillConstants$DynamicAnimationTypes[]{DYNAMIC_ANIMATION_BLOCKING, DYNAMIC_ANIMATION_GANK_ATTACK, DYNAMIC_ANIMATION_GANK_CHARGE, DYNAMIC_ANIMATION_HALBERD, DYNAMIC_ANIMATION_KNIVES, DYNAMIC_ANIMATION_MELEE_POWER, DYNAMIC_ANIMATION_MOUNT_ATTACK, DYNAMIC_ANIMATION_SINGLEHAND, DYNAMIC_ANIMATION_TWO_HANDED, DYNAMIC_ANIMATION_WHIRLWIND};
    }

    static {
        wqt = SFSkillConstants$DynamicAnimationTypes.ipk();
    }
}

