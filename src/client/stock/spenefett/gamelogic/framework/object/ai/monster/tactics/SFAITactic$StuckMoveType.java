// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.monster.tactics;

final class SFAITactic$StuckMoveType
extends Enum {
    public static final /* enum */ SFAITactic$StuckMoveType NO_STUCK = new SFAITactic$StuckMoveType("NO_STUCK", 0);
    public static final /* enum */ SFAITactic$StuckMoveType TRY_BACK = new SFAITactic$StuckMoveType("TRY_BACK", 1);
    public static final /* enum */ SFAITactic$StuckMoveType TRY_JUMP_LATER = new SFAITactic$StuckMoveType("TRY_JUMP_LATER", 2);
    public static final /* enum */ SFAITactic$StuckMoveType TRY_JUMP_NOW = new SFAITactic$StuckMoveType("TRY_JUMP_NOW", 3);
    public static final /* enum */ SFAITactic$StuckMoveType TRY_LEFT = new SFAITactic$StuckMoveType("TRY_LEFT", 4);
    public static final /* enum */ SFAITactic$StuckMoveType TRY_RIGHT = new SFAITactic$StuckMoveType("TRY_RIGHT", 5);
    private static final /* synthetic */ SFAITactic$StuckMoveType[] isz;

    public static SFAITactic$StuckMoveType[] values() {
        return (SFAITactic$StuckMoveType[])isz.clone();
    }

    public static SFAITactic$StuckMoveType valueOf(String string) {
        return Enum.valueOf(SFAITactic$StuckMoveType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAITactic$StuckMoveType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAITactic$StuckMoveType[] dgf() {
        return new SFAITactic$StuckMoveType[]{NO_STUCK, TRY_BACK, TRY_JUMP_LATER, TRY_JUMP_NOW, TRY_LEFT, TRY_RIGHT};
    }

    static {
        isz = SFAITactic$StuckMoveType.dgf();
    }
}

