// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate.journal.harvester;

public enum SFFriendActions {
    NONE,
    SEND_A_REQUEST,
    REMOVE_FROM_FRIENDS,
    REJECT_REQUEST,
    ACCEPT_REQUEST,
    IGNORE_PLAYER,
    REMOVE_MY_REQUESTS;

    private static final SFFriendActions[] fVN;

    public static final int getValueCount() {
        return fVN.length;
    }

    public static boolean isValidOrdinal(int n2) {
        return n2 >= 0 && n2 < SFFriendActions.getValueCount();
    }

    static {
        fVN = (SFFriendActions[])SFFriendActions.class.getEnumConstants();
    }
}

