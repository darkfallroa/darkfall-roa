// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.monster.movementstate;

public final class SFAIAirMovementState$PairDirection
extends Enum {
    public static final /* enum */ SFAIAirMovementState$PairDirection OPPOSITE = new SFAIAirMovementState$PairDirection("OPPOSITE", 0);
    public static final /* enum */ SFAIAirMovementState$PairDirection RANDOM = new SFAIAirMovementState$PairDirection("RANDOM", 1);
    public static final /* enum */ SFAIAirMovementState$PairDirection DIRECT = new SFAIAirMovementState$PairDirection("DIRECT", 2);
    public static final /* enum */ SFAIAirMovementState$PairDirection SIMILAR = new SFAIAirMovementState$PairDirection("SIMILAR", 3);
    private static final /* synthetic */ SFAIAirMovementState$PairDirection[] iov;

    public static SFAIAirMovementState$PairDirection[] values() {
        return (SFAIAirMovementState$PairDirection[])iov.clone();
    }

    public static SFAIAirMovementState$PairDirection valueOf(String string) {
        return Enum.valueOf(SFAIAirMovementState$PairDirection.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAIAirMovementState$PairDirection() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAIAirMovementState$PairDirection[] dch() {
        return new SFAIAirMovementState$PairDirection[]{OPPOSITE, RANDOM, DIRECT, SIMILAR};
    }

    static {
        iov = SFAIAirMovementState$PairDirection.dch();
    }
}

