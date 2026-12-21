// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.chat;

public final class SFChatUICommand
extends Enum {
    public static final /* enum */ SFChatUICommand CHAT_CONFIGURE_GLOBAL = new SFChatUICommand("CHAT_CONFIGURE_GLOBAL", 0);
    public static final /* enum */ SFChatUICommand CHAT_CONFIGURE_WINDOW = new SFChatUICommand("CHAT_CONFIGURE_WINDOW", 1);
    public static final /* enum */ SFChatUICommand CHAT_CONFIGURE_TAB = new SFChatUICommand("CHAT_CONFIGURE_TAB", 2);
    public static final /* enum */ SFChatUICommand CHAT_RENAME_WINDOW = new SFChatUICommand("CHAT_RENAME_WINDOW", 3);
    public static final /* enum */ SFChatUICommand GM_DYNAMIC_PORTALS = new SFChatUICommand("GM_DYNAMIC_PORTALS", 4);
    public static final /* enum */ SFChatUICommand GM_PLAY_SOUND = new SFChatUICommand("GM_PLAY_SOUND", 5);
    private static final /* synthetic */ SFChatUICommand[] apcu;

    public static SFChatUICommand[] values() {
        return (SFChatUICommand[])apcu.clone();
    }

    public static SFChatUICommand valueOf(String string) {
        return Enum.valueOf(SFChatUICommand.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFChatUICommand() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFChatUICommand[] mrp() {
        return new SFChatUICommand[]{CHAT_CONFIGURE_GLOBAL, CHAT_CONFIGURE_WINDOW, CHAT_CONFIGURE_TAB, CHAT_RENAME_WINDOW, GM_DYNAMIC_PORTALS, GM_PLAY_SOUND};
    }

    static {
        apcu = SFChatUICommand.mrp();
    }
}

