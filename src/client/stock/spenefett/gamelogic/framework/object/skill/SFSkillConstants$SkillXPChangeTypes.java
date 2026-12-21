// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public final class SFSkillConstants$SkillXPChangeTypes
extends Enum {
    public static final /* enum */ SFSkillConstants$SkillXPChangeTypes DOWNGRADE_XP = new SFSkillConstants$SkillXPChangeTypes("DOWNGRADE_XP", 0);
    public static final /* enum */ SFSkillConstants$SkillXPChangeTypes GAIN_XP = new SFSkillConstants$SkillXPChangeTypes("GAIN_XP", 1);
    public static final /* enum */ SFSkillConstants$SkillXPChangeTypes NO_XP_CHANGE = new SFSkillConstants$SkillXPChangeTypes("NO_XP_CHANGE", 2);
    private static final /* synthetic */ SFSkillConstants$SkillXPChangeTypes[] wri;

    public static SFSkillConstants$SkillXPChangeTypes[] values() {
        return (SFSkillConstants$SkillXPChangeTypes[])wri.clone();
    }

    public static SFSkillConstants$SkillXPChangeTypes valueOf(String string) {
        return Enum.valueOf(SFSkillConstants$SkillXPChangeTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSkillConstants$SkillXPChangeTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFSkillConstants$SkillXPChangeTypes[] ipv() {
        return new SFSkillConstants$SkillXPChangeTypes[]{DOWNGRADE_XP, GAIN_XP, NO_XP_CHANGE};
    }

    static {
        wri = SFSkillConstants$SkillXPChangeTypes.ipv();
    }
}

