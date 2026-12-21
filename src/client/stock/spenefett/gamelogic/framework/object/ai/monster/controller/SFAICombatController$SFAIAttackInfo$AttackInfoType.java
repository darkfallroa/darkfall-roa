// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.monster.controller;

public final class SFAICombatController$SFAIAttackInfo$AttackInfoType
extends Enum {
    public static final /* enum */ SFAICombatController$SFAIAttackInfo$AttackInfoType MAGIC = new SFAICombatController$SFAIAttackInfo$AttackInfoType("MAGIC", 0);
    public static final /* enum */ SFAICombatController$SFAIAttackInfo$AttackInfoType MELEE = new SFAICombatController$SFAIAttackInfo$AttackInfoType("MELEE", 1);
    public static final /* enum */ SFAICombatController$SFAIAttackInfo$AttackInfoType RANGE = new SFAICombatController$SFAIAttackInfo$AttackInfoType("RANGE", 2);
    public static final /* enum */ SFAICombatController$SFAIAttackInfo$AttackInfoType THROW = new SFAICombatController$SFAIAttackInfo$AttackInfoType("THROW", 3);
    private static final /* synthetic */ SFAICombatController$SFAIAttackInfo$AttackInfoType[] ike;

    public static SFAICombatController$SFAIAttackInfo$AttackInfoType[] values() {
        return (SFAICombatController$SFAIAttackInfo$AttackInfoType[])ike.clone();
    }

    public static SFAICombatController$SFAIAttackInfo$AttackInfoType valueOf(String string) {
        return Enum.valueOf(SFAICombatController$SFAIAttackInfo$AttackInfoType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAICombatController$SFAIAttackInfo$AttackInfoType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAICombatController$SFAIAttackInfo$AttackInfoType[] cwx() {
        return new SFAICombatController$SFAIAttackInfo$AttackInfoType[]{MAGIC, MELEE, RANGE, THROW};
    }

    static {
        ike = SFAICombatController$SFAIAttackInfo$AttackInfoType.cwx();
    }
}

