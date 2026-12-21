// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public enum SFActiveSkill$SkillStates {
    IDLE,
    CHARGING,
    AWAITING_CHARGINGTIMER_TIMEOUT,
    AWAITING_STOP_MESSAGE,
    PRE_ATTACK,
    PERFORMING,
    POST_ATTACK;


    public static SFActiveSkill$SkillStates getSkillState(int n2) {
        SFActiveSkill$SkillStates[] sFActiveSkill$SkillStatesArray = SFActiveSkill$SkillStates.values();
        if (n2 < 0 || n2 >= sFActiveSkill$SkillStatesArray.length) {
            dkh.c(5, "SkillStates", "getSkillState() Ordinal is invalid.");
            return null;
        }
        return sFActiveSkill$SkillStatesArray[n2];
    }
}

