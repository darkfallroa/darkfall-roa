// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public final class SFXPGainCategories
extends Enum {
    public static final /* enum */ SFXPGainCategories AllMultiplier = new SFXPGainCategories("AllMultiplier", 0);
    public static final /* enum */ SFXPGainCategories Base = new SFXPGainCategories("Base", 1);
    public static final /* enum */ SFXPGainCategories Crafting = new SFXPGainCategories("Crafting", 2);
    public static final /* enum */ SFXPGainCategories Melee = new SFXPGainCategories("Melee", 3);
    public static final /* enum */ SFXPGainCategories AttackByMonster = new SFXPGainCategories("AttackByMonster", 4);
    public static final /* enum */ SFXPGainCategories MonsterAttack = new SFXPGainCategories("MonsterAttack", 5);
    public static final /* enum */ SFXPGainCategories MonsterAttackDebuff = new SFXPGainCategories("MonsterAttackDebuff", 6);
    public static final /* enum */ SFXPGainCategories ResistanceSkills = new SFXPGainCategories("ResistanceSkills", 7);
    public static final /* enum */ SFXPGainCategories Spells = new SFXPGainCategories("Spells", 8);
    public static final /* enum */ SFXPGainCategories SpellHeirs = new SFXPGainCategories("SpellHeirs", 9);
    private static final /* synthetic */ SFXPGainCategories[] wyw;

    public static SFXPGainCategories[] values() {
        return (SFXPGainCategories[])wyw.clone();
    }

    public static SFXPGainCategories valueOf(String string) {
        return Enum.valueOf(SFXPGainCategories.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFXPGainCategories() {
        void var2_-1;
        void var1_-1;
    }

    public static SFXPGainCategories getValueByName(String string) {
        if (string == null) {
            return null;
        }
        for (SFXPGainCategories sFXPGainCategories : SFXPGainCategories.values()) {
            if (sFXPGainCategories.name().compareToIgnoreCase(string) != 0) continue;
            return sFXPGainCategories;
        }
        return null;
    }

    private static /* synthetic */ SFXPGainCategories[] iqv() {
        return new SFXPGainCategories[]{AllMultiplier, Base, Crafting, Melee, AttackByMonster, MonsterAttack, MonsterAttackDebuff, ResistanceSkills, Spells, SpellHeirs};
    }

    static {
        wyw = SFXPGainCategories.iqv();
    }
}

