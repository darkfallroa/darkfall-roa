// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.monster.tactics;

public final class SFAIPetTacticBase$FallState
extends Enum {
    public static final /* enum */ SFAIPetTacticBase$FallState NONE = new SFAIPetTacticBase$FallState("NONE", 0);
    public static final /* enum */ SFAIPetTacticBase$FallState RESCUE = new SFAIPetTacticBase$FallState("RESCUE", 1);
    public static final /* enum */ SFAIPetTacticBase$FallState GIVE_UP = new SFAIPetTacticBase$FallState("GIVE_UP", 2);
    private static final /* synthetic */ SFAIPetTacticBase$FallState[] cdfx;

    public static SFAIPetTacticBase$FallState[] values() {
        return (SFAIPetTacticBase$FallState[])cdfx.clone();
    }

    public static SFAIPetTacticBase$FallState valueOf(String string) {
        return Enum.valueOf(SFAIPetTacticBase$FallState.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAIPetTacticBase$FallState() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAIPetTacticBase$FallState[] unb() {
        return new SFAIPetTacticBase$FallState[]{NONE, RESCUE, GIVE_UP};
    }

    static {
        cdfx = SFAIPetTacticBase$FallState.unb();
    }
}

