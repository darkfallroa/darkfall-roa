// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.alignment;

public final class SFAlignmentSideState
extends Enum {
    public static final /* enum */ SFAlignmentSideState PENDING = new SFAlignmentSideState("PENDING", 0);
    public static final /* enum */ SFAlignmentSideState ANSWERED = new SFAlignmentSideState("ANSWERED", 1);
    public static final /* enum */ SFAlignmentSideState UNREACHABLE = new SFAlignmentSideState("UNREACHABLE", 2);
    private static final /* synthetic */ SFAlignmentSideState[] cldn;

    public static SFAlignmentSideState[] values() {
        return (SFAlignmentSideState[])cldn.clone();
    }

    public static SFAlignmentSideState valueOf(String string) {
        return Enum.valueOf(SFAlignmentSideState.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAlignmentSideState() {
        void var2_-1;
        void var1_-1;
    }

    public static boolean isSettled(SFAlignmentSideState sFAlignmentSideState, SFAlignmentSideState sFAlignmentSideState2) {
        return sFAlignmentSideState != PENDING && sFAlignmentSideState2 != PENDING;
    }

    public static boolean isErrorOutcome(SFAlignmentSideState sFAlignmentSideState, SFAlignmentSideState sFAlignmentSideState2) {
        return sFAlignmentSideState == UNREACHABLE || sFAlignmentSideState2 == UNREACHABLE;
    }

    private static /* synthetic */ SFAlignmentSideState[] wem() {
        return new SFAlignmentSideState[]{PENDING, ANSWERED, UNREACHABLE};
    }

    static {
        cldn = SFAlignmentSideState.wem();
    }
}

