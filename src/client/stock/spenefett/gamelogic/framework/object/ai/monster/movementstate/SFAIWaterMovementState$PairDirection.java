// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.monster.movementstate;

public final class SFAIWaterMovementState$PairDirection
extends Enum {
    public static final /* enum */ SFAIWaterMovementState$PairDirection OPPOSITE = new SFAIWaterMovementState$PairDirection("OPPOSITE", 0);
    public static final /* enum */ SFAIWaterMovementState$PairDirection RANDOM = new SFAIWaterMovementState$PairDirection("RANDOM", 1);
    public static final /* enum */ SFAIWaterMovementState$PairDirection SIMILAR = new SFAIWaterMovementState$PairDirection("SIMILAR", 2);
    private static final /* synthetic */ SFAIWaterMovementState$PairDirection[] iqs;

    public static SFAIWaterMovementState$PairDirection[] values() {
        return (SFAIWaterMovementState$PairDirection[])iqs.clone();
    }

    public static SFAIWaterMovementState$PairDirection valueOf(String string) {
        return Enum.valueOf(SFAIWaterMovementState$PairDirection.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAIWaterMovementState$PairDirection() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAIWaterMovementState$PairDirection[] ddt() {
        return new SFAIWaterMovementState$PairDirection[]{OPPOSITE, RANDOM, SIMILAR};
    }

    static {
        iqs = SFAIWaterMovementState$PairDirection.ddt();
    }
}

