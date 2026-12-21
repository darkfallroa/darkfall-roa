// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$XPGainParamTypes;

class djg {
    static final /* synthetic */ int[] xeh;

    static {
        xeh = new int[SFSkillConstants$XPGainParamTypes.values().length];
        try {
            djg.xeh[SFSkillConstants$XPGainParamTypes.XP_GAIN_AFTER_MONSTER_ATTACK.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            djg.xeh[SFSkillConstants$XPGainParamTypes.XP_GAIN_AFTER_SPELL_ATTACK.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            djg.xeh[SFSkillConstants$XPGainParamTypes.XP_GAIN_AFTER_SPELL_MONSTER_ATTACK.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

