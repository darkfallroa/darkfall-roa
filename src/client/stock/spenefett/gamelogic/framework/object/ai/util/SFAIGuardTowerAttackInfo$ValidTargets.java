// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.util;

public final class SFAIGuardTowerAttackInfo$ValidTargets
extends Enum {
    public static final /* enum */ SFAIGuardTowerAttackInfo$ValidTargets ANY = new SFAIGuardTowerAttackInfo$ValidTargets("ANY", 0);
    public static final /* enum */ SFAIGuardTowerAttackInfo$ValidTargets LAWFUL = new SFAIGuardTowerAttackInfo$ValidTargets("LAWFUL", 1);
    public static final /* enum */ SFAIGuardTowerAttackInfo$ValidTargets LAWLESS = new SFAIGuardTowerAttackInfo$ValidTargets("LAWLESS", 2);
    private static final /* synthetic */ SFAIGuardTowerAttackInfo$ValidTargets[] jbt;

    public static SFAIGuardTowerAttackInfo$ValidTargets[] values() {
        return (SFAIGuardTowerAttackInfo$ValidTargets[])jbt.clone();
    }

    public static SFAIGuardTowerAttackInfo$ValidTargets valueOf(String string) {
        return Enum.valueOf(SFAIGuardTowerAttackInfo$ValidTargets.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAIGuardTowerAttackInfo$ValidTargets() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAIGuardTowerAttackInfo$ValidTargets[] dlp() {
        return new SFAIGuardTowerAttackInfo$ValidTargets[]{ANY, LAWFUL, LAWLESS};
    }

    static {
        jbt = SFAIGuardTowerAttackInfo$ValidTargets.dlp();
    }
}

