// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate.journal.harvester;

public final class SFFriendActions
extends Enum {
    public static final /* enum */ SFFriendActions NONE = new SFFriendActions("NONE", 0);
    public static final /* enum */ SFFriendActions SEND_A_REQUEST = new SFFriendActions("SEND_A_REQUEST", 1);
    public static final /* enum */ SFFriendActions REMOVE_FROM_FRIENDS = new SFFriendActions("REMOVE_FROM_FRIENDS", 2);
    public static final /* enum */ SFFriendActions REJECT_REQUEST = new SFFriendActions("REJECT_REQUEST", 3);
    public static final /* enum */ SFFriendActions ACCEPT_REQUEST = new SFFriendActions("ACCEPT_REQUEST", 4);
    public static final /* enum */ SFFriendActions IGNORE_PLAYER = new SFFriendActions("IGNORE_PLAYER", 5);
    public static final /* enum */ SFFriendActions REMOVE_MY_REQUESTS = new SFFriendActions("REMOVE_MY_REQUESTS", 6);
    private static final SFFriendActions[] acec;
    private static final /* synthetic */ SFFriendActions[] aced;

    public static SFFriendActions[] values() {
        return (SFFriendActions[])aced.clone();
    }

    public static SFFriendActions valueOf(String string) {
        return Enum.valueOf(SFFriendActions.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFFriendActions() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return acec.length;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < SFFriendActions.getValueCount();
    }

    private static /* synthetic */ SFFriendActions[] koc() {
        return new SFFriendActions[]{NONE, SEND_A_REQUEST, REMOVE_FROM_FRIENDS, REJECT_REQUEST, ACCEPT_REQUEST, IGNORE_PLAYER, REMOVE_MY_REQUESTS};
    }

    static {
        aced = SFFriendActions.koc();
        acec = (SFFriendActions[])SFFriendActions.class.getEnumConstants();
    }
}

