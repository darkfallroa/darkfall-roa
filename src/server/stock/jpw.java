// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillXPChangeTypes;

class jpw {
    static final /* synthetic */ int[] aFd;
    static final /* synthetic */ int[] jNK;

    static {
        jNK = new int[SFSkillConstants$SkillXPChangeTypes.values().length];
        try {
            jpw.jNK[SFSkillConstants$SkillXPChangeTypes.DOWNGRADE_XP.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jpw.jNK[SFSkillConstants$SkillXPChangeTypes.GAIN_XP.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jpw.jNK[SFSkillConstants$SkillXPChangeTypes.NO_XP_CHANGE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        aFd = new int[SFActiveSkill$SkillStates.values().length];
        try {
            jpw.aFd[SFActiveSkill$SkillStates.CHARGING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jpw.aFd[SFActiveSkill$SkillStates.AWAITING_STOP_MESSAGE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jpw.aFd[SFActiveSkill$SkillStates.PRE_ATTACK.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jpw.aFd[SFActiveSkill$SkillStates.PERFORMING.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jpw.aFd[SFActiveSkill$SkillStates.POST_ATTACK.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jpw.aFd[SFActiveSkill$SkillStates.IDLE.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

