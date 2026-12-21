// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.journal.harvester.SFFriendActions;

class eij {
    static final /* synthetic */ int[] achj;

    static {
        achj = new int[SFFriendActions.values().length];
        try {
            eij.achj[SFFriendActions.SEND_A_REQUEST.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eij.achj[SFFriendActions.REMOVE_FROM_FRIENDS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

