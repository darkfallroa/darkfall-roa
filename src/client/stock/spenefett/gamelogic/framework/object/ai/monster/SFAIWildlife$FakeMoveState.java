// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.monster;

public final class SFAIWildlife$FakeMoveState
extends Enum {
    public static final /* enum */ SFAIWildlife$FakeMoveState IDLE = new SFAIWildlife$FakeMoveState("IDLE", 0);
    public static final /* enum */ SFAIWildlife$FakeMoveState DEEP_IDLE = new SFAIWildlife$FakeMoveState("DEEP_IDLE", 1);
    public static final /* enum */ SFAIWildlife$FakeMoveState ROAM = new SFAIWildlife$FakeMoveState("ROAM", 2);
    public static final /* enum */ SFAIWildlife$FakeMoveState PANIC = new SFAIWildlife$FakeMoveState("PANIC", 3);
    public static final /* enum */ SFAIWildlife$FakeMoveState AFRAID = new SFAIWildlife$FakeMoveState("AFRAID", 4);
    public static final /* enum */ SFAIWildlife$FakeMoveState DEAD = new SFAIWildlife$FakeMoveState("DEAD", 5);
    public static final /* enum */ SFAIWildlife$FakeMoveState NONE = new SFAIWildlife$FakeMoveState("NONE", 6);
    private static final /* synthetic */ SFAIWildlife$FakeMoveState[] ijk;

    public static SFAIWildlife$FakeMoveState[] values() {
        return (SFAIWildlife$FakeMoveState[])ijk.clone();
    }

    public static SFAIWildlife$FakeMoveState valueOf(String string) {
        return Enum.valueOf(SFAIWildlife$FakeMoveState.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAIWildlife$FakeMoveState() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAIWildlife$FakeMoveState[] cwu() {
        return new SFAIWildlife$FakeMoveState[]{IDLE, DEEP_IDLE, ROAM, PANIC, AFRAID, DEAD, NONE};
    }

    static {
        ijk = SFAIWildlife$FakeMoveState.cwu();
    }
}

