// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.journal.harvester.SFFriendActions;

class ki {
    static final /* synthetic */ int[] pz;

    static {
        pz = new int[SFFriendActions.values().length];
        try {
            ki.pz[SFFriendActions.SEND_A_REQUEST.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ki.pz[SFFriendActions.REMOVE_FROM_FRIENDS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

