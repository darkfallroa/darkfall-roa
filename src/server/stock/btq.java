// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$XPGainParamTypes;

class btq {
    static final /* synthetic */ int[] cQp;

    static {
        cQp = new int[SFSkillConstants$XPGainParamTypes.values().length];
        try {
            btq.cQp[SFSkillConstants$XPGainParamTypes.XP_GAIN_AFTER_MONSTER_ATTACK.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            btq.cQp[SFSkillConstants$XPGainParamTypes.XP_GAIN_AFTER_SPELL_ATTACK.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            btq.cQp[SFSkillConstants$XPGainParamTypes.XP_GAIN_AFTER_SPELL_MONSTER_ATTACK.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

