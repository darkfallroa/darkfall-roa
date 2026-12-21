// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol;

public final class SFPlayerAttachHandler$SFPlayerAttachState
extends Enum {
    public static final /* enum */ SFPlayerAttachHandler$SFPlayerAttachState NOT_ATTACHED = new SFPlayerAttachHandler$SFPlayerAttachState("NOT_ATTACHED", 0);
    public static final /* enum */ SFPlayerAttachHandler$SFPlayerAttachState ATTACHING_TO_OTHER_PLAYER = new SFPlayerAttachHandler$SFPlayerAttachState("ATTACHING_TO_OTHER_PLAYER", 1);
    public static final /* enum */ SFPlayerAttachHandler$SFPlayerAttachState ATTACHED_TO_OTHER_PLAYER = new SFPlayerAttachHandler$SFPlayerAttachState("ATTACHED_TO_OTHER_PLAYER", 2);
    public static final /* enum */ SFPlayerAttachHandler$SFPlayerAttachState DETACHING_FROM_OTHER_PLAYER = new SFPlayerAttachHandler$SFPlayerAttachState("DETACHING_FROM_OTHER_PLAYER", 3);
    public static final /* enum */ SFPlayerAttachHandler$SFPlayerAttachState OTHER_PLAYER_ATTACHED_TO_ME = new SFPlayerAttachHandler$SFPlayerAttachState("OTHER_PLAYER_ATTACHED_TO_ME", 4);
    private static final /* synthetic */ SFPlayerAttachHandler$SFPlayerAttachState[] dxe;

    public static SFPlayerAttachHandler$SFPlayerAttachState[] values() {
        return (SFPlayerAttachHandler$SFPlayerAttachState[])dxe.clone();
    }

    public static SFPlayerAttachHandler$SFPlayerAttachState valueOf(String string) {
        return Enum.valueOf(SFPlayerAttachHandler$SFPlayerAttachState.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFPlayerAttachHandler$SFPlayerAttachState() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFPlayerAttachHandler$SFPlayerAttachState[] bca() {
        return new SFPlayerAttachHandler$SFPlayerAttachState[]{NOT_ATTACHED, ATTACHING_TO_OTHER_PLAYER, ATTACHED_TO_OTHER_PLAYER, DETACHING_FROM_OTHER_PLAYER, OTHER_PLAYER_ATTACHED_TO_ME};
    }

    static {
        dxe = SFPlayerAttachHandler$SFPlayerAttachState.bca();
    }
}

