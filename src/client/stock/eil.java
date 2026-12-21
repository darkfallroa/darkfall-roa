// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.journal.harvester.SFFriendActions;

class eil {
    static final /* synthetic */ int[] achu;

    static {
        achu = new int[SFFriendActions.values().length];
        try {
            eil.achu[SFFriendActions.REJECT_REQUEST.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eil.achu[SFFriendActions.IGNORE_PLAYER.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eil.achu[SFFriendActions.ACCEPT_REQUEST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eil.achu[SFFriendActions.REMOVE_MY_REQUESTS.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

