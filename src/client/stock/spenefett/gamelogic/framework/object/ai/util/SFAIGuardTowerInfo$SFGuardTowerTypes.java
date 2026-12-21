// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.util;

public final class SFAIGuardTowerInfo$SFGuardTowerTypes
extends Enum {
    public static final /* enum */ SFAIGuardTowerInfo$SFGuardTowerTypes NPCCITY = new SFAIGuardTowerInfo$SFGuardTowerTypes("NPCCITY", 0);
    public static final /* enum */ SFAIGuardTowerInfo$SFGuardTowerTypes CLAN = new SFAIGuardTowerInfo$SFGuardTowerTypes("CLAN", 1);
    public static final /* enum */ SFAIGuardTowerInfo$SFGuardTowerTypes FACTION = new SFAIGuardTowerInfo$SFGuardTowerTypes("FACTION", 2);
    public static final /* enum */ SFAIGuardTowerInfo$SFGuardTowerTypes TUTORIAL = new SFAIGuardTowerInfo$SFGuardTowerTypes("TUTORIAL", 3);
    private static final /* synthetic */ SFAIGuardTowerInfo$SFGuardTowerTypes[] jcc;

    public static SFAIGuardTowerInfo$SFGuardTowerTypes[] values() {
        return (SFAIGuardTowerInfo$SFGuardTowerTypes[])jcc.clone();
    }

    public static SFAIGuardTowerInfo$SFGuardTowerTypes valueOf(String string) {
        return Enum.valueOf(SFAIGuardTowerInfo$SFGuardTowerTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAIGuardTowerInfo$SFGuardTowerTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAIGuardTowerInfo$SFGuardTowerTypes[] dlw() {
        return new SFAIGuardTowerInfo$SFGuardTowerTypes[]{NPCCITY, CLAN, FACTION, TUTORIAL};
    }

    static {
        jcc = SFAIGuardTowerInfo$SFGuardTowerTypes.dlw();
    }
}

