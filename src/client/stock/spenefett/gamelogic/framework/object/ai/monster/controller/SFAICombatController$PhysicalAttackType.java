// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.monster.controller;

public final class SFAICombatController$PhysicalAttackType
extends Enum {
    public static final /* enum */ SFAICombatController$PhysicalAttackType NORMAL = new SFAICombatController$PhysicalAttackType("NORMAL", 0);
    public static final /* enum */ SFAICombatController$PhysicalAttackType DISARM = new SFAICombatController$PhysicalAttackType("DISARM", 1);
    public static final /* enum */ SFAICombatController$PhysicalAttackType ALTSPECIAL = new SFAICombatController$PhysicalAttackType("ALTSPECIAL", 2);
    public static final /* enum */ SFAICombatController$PhysicalAttackType ANTITANK = new SFAICombatController$PhysicalAttackType("ANTITANK", 3);
    private static final /* synthetic */ SFAICombatController$PhysicalAttackType[] ijp;

    public static SFAICombatController$PhysicalAttackType[] values() {
        return (SFAICombatController$PhysicalAttackType[])ijp.clone();
    }

    public static SFAICombatController$PhysicalAttackType valueOf(String string) {
        return Enum.valueOf(SFAICombatController$PhysicalAttackType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAICombatController$PhysicalAttackType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAICombatController$PhysicalAttackType[] cwv() {
        return new SFAICombatController$PhysicalAttackType[]{NORMAL, DISARM, ALTSPECIAL, ANTITANK};
    }

    static {
        ijp = SFAICombatController$PhysicalAttackType.cwv();
    }
}

