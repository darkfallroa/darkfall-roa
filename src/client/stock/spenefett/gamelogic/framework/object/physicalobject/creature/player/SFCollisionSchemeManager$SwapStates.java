// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.physicalobject.creature.player;

public final class SFCollisionSchemeManager$SwapStates
extends Enum {
    public static final /* enum */ SFCollisionSchemeManager$SwapStates NOT_SWAPPING = new SFCollisionSchemeManager$SwapStates("NOT_SWAPPING", 0);
    public static final /* enum */ SFCollisionSchemeManager$SwapStates AWAITING_SENDING_SWAP_REQUEST = new SFCollisionSchemeManager$SwapStates("AWAITING_SENDING_SWAP_REQUEST", 1);
    public static final /* enum */ SFCollisionSchemeManager$SwapStates AWAITING_SWAP_RESPONSE = new SFCollisionSchemeManager$SwapStates("AWAITING_SWAP_RESPONSE", 2);
    public static final /* enum */ SFCollisionSchemeManager$SwapStates AWAITING_SWAP_RESPONSE_AND_RESENDING = new SFCollisionSchemeManager$SwapStates("AWAITING_SWAP_RESPONSE_AND_RESENDING", 3);
    private static final /* synthetic */ SFCollisionSchemeManager$SwapStates[] rhi;

    public static SFCollisionSchemeManager$SwapStates[] values() {
        return (SFCollisionSchemeManager$SwapStates[])rhi.clone();
    }

    public static SFCollisionSchemeManager$SwapStates valueOf(String string) {
        return Enum.valueOf(SFCollisionSchemeManager$SwapStates.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFCollisionSchemeManager$SwapStates() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFCollisionSchemeManager$SwapStates[] hcu() {
        return new SFCollisionSchemeManager$SwapStates[]{NOT_SWAPPING, AWAITING_SENDING_SWAP_REQUEST, AWAITING_SWAP_RESPONSE, AWAITING_SWAP_RESPONSE_AND_RESENDING};
    }

    static {
        rhi = SFCollisionSchemeManager$SwapStates.hcu();
    }
}

