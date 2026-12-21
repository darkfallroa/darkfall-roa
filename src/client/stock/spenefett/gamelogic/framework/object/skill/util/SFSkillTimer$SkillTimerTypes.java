// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill.util;

public final class SFSkillTimer$SkillTimerTypes
extends Enum {
    public static final /* enum */ SFSkillTimer$SkillTimerTypes SKILLTIMER = new SFSkillTimer$SkillTimerTypes("SKILLTIMER", 0);
    public static final /* enum */ SFSkillTimer$SkillTimerTypes SKILLTIMER_ATTACK = new SFSkillTimer$SkillTimerTypes("SKILLTIMER_ATTACK", 1);
    public static final /* enum */ SFSkillTimer$SkillTimerTypes SKILLTIMER_MULTI_ATTACK = new SFSkillTimer$SkillTimerTypes("SKILLTIMER_MULTI_ATTACK", 2);
    public static final /* enum */ SFSkillTimer$SkillTimerTypes SKILLTIMER_RESTART_BLOCKING = new SFSkillTimer$SkillTimerTypes("SKILLTIMER_RESTART_BLOCKING", 3);
    private static final /* synthetic */ SFSkillTimer$SkillTimerTypes[] xsf;

    public static SFSkillTimer$SkillTimerTypes[] values() {
        return (SFSkillTimer$SkillTimerTypes[])xsf.clone();
    }

    public static SFSkillTimer$SkillTimerTypes valueOf(String string) {
        return Enum.valueOf(SFSkillTimer$SkillTimerTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSkillTimer$SkillTimerTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFSkillTimer$SkillTimerTypes getSkillTimerType(String string) {
        if (string == null) {
            nhv.aav(5, "SkillTimerTypes", "getSkillTimerType() SkillTimerName is null.");
            return null;
        }
        SFSkillTimer$SkillTimerTypes[] sFSkillTimer$SkillTimerTypesArray = SFSkillTimer$SkillTimerTypes.values();
        for (int i = 0; i < sFSkillTimer$SkillTimerTypesArray.length; ++i) {
            if (!sFSkillTimer$SkillTimerTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFSkillTimer$SkillTimerTypesArray[i];
        }
        nhv.aav(5, "SkillTimerTypes", "getSkillTimerType() SkillTimerName '" + string + "' is invalid.");
        return null;
    }

    private static /* synthetic */ SFSkillTimer$SkillTimerTypes[] jao() {
        return new SFSkillTimer$SkillTimerTypes[]{SKILLTIMER, SKILLTIMER_ATTACK, SKILLTIMER_MULTI_ATTACK, SKILLTIMER_RESTART_BLOCKING};
    }

    static {
        xsf = SFSkillTimer$SkillTimerTypes.jao();
    }
}

