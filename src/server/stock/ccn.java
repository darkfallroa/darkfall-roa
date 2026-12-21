// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.creature.monster.SFCollisionSchemeManagerMonster$SwapStates;

class ccn {
    static final /* synthetic */ int[] dxU;

    static {
        dxU = new int[SFCollisionSchemeManagerMonster$SwapStates.values().length];
        try {
            ccn.dxU[SFCollisionSchemeManagerMonster$SwapStates.NOT_SWAPPING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ccn.dxU[SFCollisionSchemeManagerMonster$SwapStates.AWAITING_SENDING_SWAP_REQUEST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ccn.dxU[SFCollisionSchemeManagerMonster$SwapStates.AWAITING_SWAP_RESPONSE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ccn.dxU[SFCollisionSchemeManagerMonster$SwapStates.AWAITING_SWAP_RESPONSE_AND_RESENDING.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

