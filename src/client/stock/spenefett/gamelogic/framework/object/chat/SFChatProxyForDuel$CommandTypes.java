// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

final class SFChatProxyForDuel$CommandTypes
extends Enum {
    public static final /* enum */ SFChatProxyForDuel$CommandTypes DUEL_INVITE = new SFChatProxyForDuel$CommandTypes("DUEL_INVITE", 0);
    public static final /* enum */ SFChatProxyForDuel$CommandTypes DUEL_SURRENDER = new SFChatProxyForDuel$CommandTypes("DUEL_SURRENDER", 1);
    private static final /* synthetic */ SFChatProxyForDuel$CommandTypes[] kal;

    public static SFChatProxyForDuel$CommandTypes[] values() {
        return (SFChatProxyForDuel$CommandTypes[])kal.clone();
    }

    public static SFChatProxyForDuel$CommandTypes valueOf(String string) {
        return Enum.valueOf(SFChatProxyForDuel$CommandTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFChatProxyForDuel$CommandTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFChatProxyForDuel$CommandTypes[] dtk() {
        return new SFChatProxyForDuel$CommandTypes[]{DUEL_INVITE, DUEL_SURRENDER};
    }

    static {
        kal = SFChatProxyForDuel$CommandTypes.dtk();
    }
}

