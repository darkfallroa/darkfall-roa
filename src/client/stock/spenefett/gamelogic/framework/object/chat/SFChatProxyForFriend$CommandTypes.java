// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

final class SFChatProxyForFriend$CommandTypes
extends Enum {
    public static final /* enum */ SFChatProxyForFriend$CommandTypes FRIEND_ADD = new SFChatProxyForFriend$CommandTypes("FRIEND_ADD", 0);
    public static final /* enum */ SFChatProxyForFriend$CommandTypes FRIEND_ACCEPT_ID = new SFChatProxyForFriend$CommandTypes("FRIEND_ACCEPT_ID", 1);
    public static final /* enum */ SFChatProxyForFriend$CommandTypes FRIEND_REJECT_ID = new SFChatProxyForFriend$CommandTypes("FRIEND_REJECT_ID", 2);
    public static final /* enum */ SFChatProxyForFriend$CommandTypes FRIEND_CANCEL_OUTGOING_ID = new SFChatProxyForFriend$CommandTypes("FRIEND_CANCEL_OUTGOING_ID", 3);
    public static final /* enum */ SFChatProxyForFriend$CommandTypes FRIEND_IGNORE_ID = new SFChatProxyForFriend$CommandTypes("FRIEND_IGNORE_ID", 4);
    public static final /* enum */ SFChatProxyForFriend$CommandTypes FRIEND_PENDING_LIST = new SFChatProxyForFriend$CommandTypes("FRIEND_PENDING_LIST", 5);
    private static final /* synthetic */ SFChatProxyForFriend$CommandTypes[] kdh;

    public static SFChatProxyForFriend$CommandTypes[] values() {
        return (SFChatProxyForFriend$CommandTypes[])kdh.clone();
    }

    public static SFChatProxyForFriend$CommandTypes valueOf(String string) {
        return Enum.valueOf(SFChatProxyForFriend$CommandTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFChatProxyForFriend$CommandTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFChatProxyForFriend$CommandTypes[] dtr() {
        return new SFChatProxyForFriend$CommandTypes[]{FRIEND_ADD, FRIEND_ACCEPT_ID, FRIEND_REJECT_ID, FRIEND_CANCEL_OUTGOING_ID, FRIEND_IGNORE_ID, FRIEND_PENDING_LIST};
    }

    static {
        kdh = SFChatProxyForFriend$CommandTypes.dtr();
    }
}

