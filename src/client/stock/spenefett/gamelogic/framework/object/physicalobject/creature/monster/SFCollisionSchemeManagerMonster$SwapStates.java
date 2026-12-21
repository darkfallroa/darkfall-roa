// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.physicalobject.creature.monster;

public final class SFCollisionSchemeManagerMonster$SwapStates
extends Enum {
    public static final /* enum */ SFCollisionSchemeManagerMonster$SwapStates NOT_SWAPPING = new SFCollisionSchemeManagerMonster$SwapStates("NOT_SWAPPING", 0);
    public static final /* enum */ SFCollisionSchemeManagerMonster$SwapStates AWAITING_SENDING_SWAP_REQUEST = new SFCollisionSchemeManagerMonster$SwapStates("AWAITING_SENDING_SWAP_REQUEST", 1);
    public static final /* enum */ SFCollisionSchemeManagerMonster$SwapStates AWAITING_SWAP_RESPONSE = new SFCollisionSchemeManagerMonster$SwapStates("AWAITING_SWAP_RESPONSE", 2);
    public static final /* enum */ SFCollisionSchemeManagerMonster$SwapStates AWAITING_SWAP_RESPONSE_AND_RESENDING = new SFCollisionSchemeManagerMonster$SwapStates("AWAITING_SWAP_RESPONSE_AND_RESENDING", 3);
    private static final /* synthetic */ SFCollisionSchemeManagerMonster$SwapStates[] rfh;

    public static SFCollisionSchemeManagerMonster$SwapStates[] values() {
        return (SFCollisionSchemeManagerMonster$SwapStates[])rfh.clone();
    }

    public static SFCollisionSchemeManagerMonster$SwapStates valueOf(String string) {
        return Enum.valueOf(SFCollisionSchemeManagerMonster$SwapStates.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFCollisionSchemeManagerMonster$SwapStates() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFCollisionSchemeManagerMonster$SwapStates[] hbw() {
        return new SFCollisionSchemeManagerMonster$SwapStates[]{NOT_SWAPPING, AWAITING_SENDING_SWAP_REQUEST, AWAITING_SWAP_RESPONSE, AWAITING_SWAP_RESPONSE_AND_RESENDING};
    }

    static {
        rfh = SFCollisionSchemeManagerMonster$SwapStates.hbw();
    }
}

