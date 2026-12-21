// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$ClientParamTypes;

class ala {
    static final /* synthetic */ int[] aFd;
    static final /* synthetic */ int[] aFe;

    static {
        aFe = new int[SFSkillConstants$ClientParamTypes.values().length];
        try {
            ala.aFe[SFSkillConstants$ClientParamTypes.NO_PARAMS.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ala.aFe[SFSkillConstants$ClientParamTypes.GUN_POSITIONAL_INFO.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ala.aFe[SFSkillConstants$ClientParamTypes.TARGETING_CONSTRAINT_DATA.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ala.aFe[SFSkillConstants$ClientParamTypes.VIEW_DATA.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        aFd = new int[SFActiveSkill$SkillStates.values().length];
        try {
            ala.aFd[SFActiveSkill$SkillStates.PERFORMING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ala.aFd[SFActiveSkill$SkillStates.POST_ATTACK.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ala.aFd[SFActiveSkill$SkillStates.PRE_ATTACK.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

