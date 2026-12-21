// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.monster.manager;

public final class SFAIGroupStrategyManager$StrategyType
extends Enum {
    public static final /* enum */ SFAIGroupStrategyManager$StrategyType GUARD = new SFAIGroupStrategyManager$StrategyType("GUARD", 0);
    public static final /* enum */ SFAIGroupStrategyManager$StrategyType PATROL = new SFAIGroupStrategyManager$StrategyType("PATROL", 1);
    private static final /* synthetic */ SFAIGroupStrategyManager$StrategyType[] cdxq;

    public static SFAIGroupStrategyManager$StrategyType[] values() {
        return (SFAIGroupStrategyManager$StrategyType[])cdxq.clone();
    }

    public static SFAIGroupStrategyManager$StrategyType valueOf(String string) {
        return Enum.valueOf(SFAIGroupStrategyManager$StrategyType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAIGroupStrategyManager$StrategyType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAIGroupStrategyManager$StrategyType[] utk() {
        return new SFAIGroupStrategyManager$StrategyType[]{GUARD, PATROL};
    }

    static {
        cdxq = SFAIGroupStrategyManager$StrategyType.utk();
    }
}

