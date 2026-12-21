// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public final class SFSkillConstants$XPGainParamTypes
extends Enum {
    public static final /* enum */ SFSkillConstants$XPGainParamTypes NO_XP_GAIN = new SFSkillConstants$XPGainParamTypes("NO_XP_GAIN", 0);
    public static final /* enum */ SFSkillConstants$XPGainParamTypes XP_GAIN_AFTER_MONSTER_ATTACK = new SFSkillConstants$XPGainParamTypes("XP_GAIN_AFTER_MONSTER_ATTACK", 1);
    public static final /* enum */ SFSkillConstants$XPGainParamTypes XP_GAIN_AFTER_SPELL_ATTACK = new SFSkillConstants$XPGainParamTypes("XP_GAIN_AFTER_SPELL_ATTACK", 2);
    public static final /* enum */ SFSkillConstants$XPGainParamTypes XP_GAIN_AFTER_SPELL_MONSTER_ATTACK = new SFSkillConstants$XPGainParamTypes("XP_GAIN_AFTER_SPELL_MONSTER_ATTACK", 3);
    public static final /* enum */ SFSkillConstants$XPGainParamTypes XP_GAIN_AFTER_MONSTER_RESISTED = new SFSkillConstants$XPGainParamTypes("XP_GAIN_AFTER_MONSTER_RESISTED", 4);
    private static final /* synthetic */ SFSkillConstants$XPGainParamTypes[] wro;

    public static SFSkillConstants$XPGainParamTypes[] values() {
        return (SFSkillConstants$XPGainParamTypes[])wro.clone();
    }

    public static SFSkillConstants$XPGainParamTypes valueOf(String string) {
        return Enum.valueOf(SFSkillConstants$XPGainParamTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSkillConstants$XPGainParamTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFSkillConstants$XPGainParamTypes[] iqb() {
        return new SFSkillConstants$XPGainParamTypes[]{NO_XP_GAIN, XP_GAIN_AFTER_MONSTER_ATTACK, XP_GAIN_AFTER_SPELL_ATTACK, XP_GAIN_AFTER_SPELL_MONSTER_ATTACK, XP_GAIN_AFTER_MONSTER_RESISTED};
    }

    static {
        wro = SFSkillConstants$XPGainParamTypes.iqb();
    }
}

