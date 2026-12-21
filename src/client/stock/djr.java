// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillXPChangeTypes;

class djr {
    static final /* synthetic */ int[] xfs;
    static final /* synthetic */ int[] xft;

    static {
        xft = new int[SFSkillConstants$SkillXPChangeTypes.values().length];
        try {
            djr.xft[SFSkillConstants$SkillXPChangeTypes.DOWNGRADE_XP.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            djr.xft[SFSkillConstants$SkillXPChangeTypes.GAIN_XP.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            djr.xft[SFSkillConstants$SkillXPChangeTypes.NO_XP_CHANGE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        xfs = new int[SFActiveSkill$SkillStates.values().length];
        try {
            djr.xfs[SFActiveSkill$SkillStates.CHARGING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            djr.xfs[SFActiveSkill$SkillStates.AWAITING_STOP_MESSAGE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            djr.xfs[SFActiveSkill$SkillStates.PRE_ATTACK.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            djr.xfs[SFActiveSkill$SkillStates.PERFORMING.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            djr.xfs[SFActiveSkill$SkillStates.POST_ATTACK.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            djr.xfs[SFActiveSkill$SkillStates.IDLE.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

