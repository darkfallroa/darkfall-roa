// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$SFAIAttackInfo$AttackInfoType;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;

class drn {
    static final /* synthetic */ int[] aFd;
    static final /* synthetic */ int[] eBK;

    static {
        eBK = new int[SFAICombatController$SFAIAttackInfo$AttackInfoType.values().length];
        try {
            drn.eBK[SFAICombatController$SFAIAttackInfo$AttackInfoType.MELEE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            drn.eBK[SFAICombatController$SFAIAttackInfo$AttackInfoType.RANGE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            drn.eBK[SFAICombatController$SFAIAttackInfo$AttackInfoType.MAGIC.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            drn.eBK[SFAICombatController$SFAIAttackInfo$AttackInfoType.THROW.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        aFd = new int[SFActiveSkill$SkillStates.values().length];
        try {
            drn.aFd[SFActiveSkill$SkillStates.IDLE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            drn.aFd[SFActiveSkill$SkillStates.AWAITING_STOP_MESSAGE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            drn.aFd[SFActiveSkill$SkillStates.CHARGING.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

