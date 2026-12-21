// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public final class SFActiveSkill$SkillStates
extends Enum {
    public static final /* enum */ SFActiveSkill$SkillStates IDLE = new SFActiveSkill$SkillStates("IDLE", 0);
    public static final /* enum */ SFActiveSkill$SkillStates CHARGING = new SFActiveSkill$SkillStates("CHARGING", 1);
    public static final /* enum */ SFActiveSkill$SkillStates AWAITING_CHARGINGTIMER_TIMEOUT = new SFActiveSkill$SkillStates("AWAITING_CHARGINGTIMER_TIMEOUT", 2);
    public static final /* enum */ SFActiveSkill$SkillStates AWAITING_STOP_MESSAGE = new SFActiveSkill$SkillStates("AWAITING_STOP_MESSAGE", 3);
    public static final /* enum */ SFActiveSkill$SkillStates PRE_ATTACK = new SFActiveSkill$SkillStates("PRE_ATTACK", 4);
    public static final /* enum */ SFActiveSkill$SkillStates PERFORMING = new SFActiveSkill$SkillStates("PERFORMING", 5);
    public static final /* enum */ SFActiveSkill$SkillStates POST_ATTACK = new SFActiveSkill$SkillStates("POST_ATTACK", 6);
    private static final /* synthetic */ SFActiveSkill$SkillStates[] vuy;

    public static SFActiveSkill$SkillStates[] values() {
        return (SFActiveSkill$SkillStates[])vuy.clone();
    }

    public static SFActiveSkill$SkillStates valueOf(String string) {
        return Enum.valueOf(SFActiveSkill$SkillStates.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFActiveSkill$SkillStates() {
        void var2_-1;
        void var1_-1;
    }

    public static SFActiveSkill$SkillStates getSkillState(int n) {
        SFActiveSkill$SkillStates[] sFActiveSkill$SkillStatesArray = SFActiveSkill$SkillStates.values();
        if (n < 0 || n >= sFActiveSkill$SkillStatesArray.length) {
            nhv.aav(5, "SkillStates", "getSkillState() Ordinal is invalid.");
            return null;
        }
        return sFActiveSkill$SkillStatesArray[n];
    }

    private static /* synthetic */ SFActiveSkill$SkillStates[] iod() {
        return new SFActiveSkill$SkillStates[]{IDLE, CHARGING, AWAITING_CHARGINGTIMER_TIMEOUT, AWAITING_STOP_MESSAGE, PRE_ATTACK, PERFORMING, POST_ATTACK};
    }

    static {
        vuy = SFActiveSkill$SkillStates.iod();
    }
}

