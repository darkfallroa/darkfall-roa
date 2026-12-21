// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.monster.controller;

public final class SFAICombatController$SpellAttackType
extends Enum {
    public static final /* enum */ SFAICombatController$SpellAttackType BUFF_RANGE = new SFAICombatController$SpellAttackType("BUFF_RANGE", 0);
    public static final /* enum */ SFAICombatController$SpellAttackType BUFF_SELF = new SFAICombatController$SpellAttackType("BUFF_SELF", 1);
    public static final /* enum */ SFAICombatController$SpellAttackType DEBUFF_RANGE = new SFAICombatController$SpellAttackType("DEBUFF_RANGE", 2);
    public static final /* enum */ SFAICombatController$SpellAttackType HEAL_RANGE = new SFAICombatController$SpellAttackType("HEAL_RANGE", 3);
    public static final /* enum */ SFAICombatController$SpellAttackType HEAL_SELF = new SFAICombatController$SpellAttackType("HEAL_SELF", 4);
    public static final /* enum */ SFAICombatController$SpellAttackType OFFENSIVE_LONG_RANGE = new SFAICombatController$SpellAttackType("OFFENSIVE_LONG_RANGE", 5);
    public static final /* enum */ SFAICombatController$SpellAttackType OFFENSIVE_SHORT_RANGE = new SFAICombatController$SpellAttackType("OFFENSIVE_SHORT_RANGE", 6);
    public static final /* enum */ SFAICombatController$SpellAttackType OFFENSIVE_SELF = new SFAICombatController$SpellAttackType("OFFENSIVE_SELF", 7);
    public static final /* enum */ SFAICombatController$SpellAttackType ANTITANK = new SFAICombatController$SpellAttackType("ANTITANK", 8);
    private static final /* synthetic */ SFAICombatController$SpellAttackType[] ikf;

    public static SFAICombatController$SpellAttackType[] values() {
        return (SFAICombatController$SpellAttackType[])ikf.clone();
    }

    public static SFAICombatController$SpellAttackType valueOf(String string) {
        return Enum.valueOf(SFAICombatController$SpellAttackType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAICombatController$SpellAttackType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAICombatController$SpellAttackType[] cwy() {
        return new SFAICombatController$SpellAttackType[]{BUFF_RANGE, BUFF_SELF, DEBUFF_RANGE, HEAL_RANGE, HEAL_SELF, OFFENSIVE_LONG_RANGE, OFFENSIVE_SHORT_RANGE, OFFENSIVE_SELF, ANTITANK};
    }

    static {
        ikf = SFAICombatController$SpellAttackType.cwy();
    }
}

