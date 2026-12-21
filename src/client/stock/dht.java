// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$ClientParamTypes;

class dht {
    static final /* synthetic */ int[] wzc;
    static final /* synthetic */ int[] wzd;

    static {
        wzd = new int[SFSkillConstants$ClientParamTypes.values().length];
        try {
            dht.wzd[SFSkillConstants$ClientParamTypes.NO_PARAMS.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dht.wzd[SFSkillConstants$ClientParamTypes.GUN_POSITIONAL_INFO.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dht.wzd[SFSkillConstants$ClientParamTypes.TARGETING_CONSTRAINT_DATA.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dht.wzd[SFSkillConstants$ClientParamTypes.VIEW_DATA.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        wzc = new int[SFActiveSkill$SkillStates.values().length];
        try {
            dht.wzc[SFActiveSkill$SkillStates.PERFORMING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dht.wzc[SFActiveSkill$SkillStates.POST_ATTACK.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dht.wzc[SFActiveSkill$SkillStates.PRE_ATTACK.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

