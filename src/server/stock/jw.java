// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.journal.harvester.SFFriendActions;

class jw {
    static final /* synthetic */ int[] pz;

    static {
        pz = new int[SFFriendActions.values().length];
        try {
            jw.pz[SFFriendActions.REJECT_REQUEST.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jw.pz[SFFriendActions.IGNORE_PLAYER.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jw.pz[SFFriendActions.ACCEPT_REQUEST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jw.pz[SFFriendActions.REMOVE_MY_REQUESTS.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

