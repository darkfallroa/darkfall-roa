// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.creature.player.SFCollisionSchemeManager$SwapStates;

class clo {
    static final /* synthetic */ int[] dJn;

    static {
        dJn = new int[SFCollisionSchemeManager$SwapStates.values().length];
        try {
            clo.dJn[SFCollisionSchemeManager$SwapStates.AWAITING_SWAP_RESPONSE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            clo.dJn[SFCollisionSchemeManager$SwapStates.AWAITING_SWAP_RESPONSE_AND_RESENDING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            clo.dJn[SFCollisionSchemeManager$SwapStates.NOT_SWAPPING.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            clo.dJn[SFCollisionSchemeManager$SwapStates.AWAITING_SENDING_SWAP_REQUEST.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

