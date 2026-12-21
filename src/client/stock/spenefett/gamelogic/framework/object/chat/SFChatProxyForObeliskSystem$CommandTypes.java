// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

final class SFChatProxyForObeliskSystem$CommandTypes
extends Enum {
    public static final /* enum */ SFChatProxyForObeliskSystem$CommandTypes GM_OBELISK_LIST_ALL = new SFChatProxyForObeliskSystem$CommandTypes("GM_OBELISK_LIST_ALL", 0);
    public static final /* enum */ SFChatProxyForObeliskSystem$CommandTypes GM_OBELISK_LIST_PENDING_SPAWN = new SFChatProxyForObeliskSystem$CommandTypes("GM_OBELISK_LIST_PENDING_SPAWN", 1);
    public static final /* enum */ SFChatProxyForObeliskSystem$CommandTypes GM_OBELISK_LIST_SPAWNED_CHESTS = new SFChatProxyForObeliskSystem$CommandTypes("GM_OBELISK_LIST_SPAWNED_CHESTS", 2);
    public static final /* enum */ SFChatProxyForObeliskSystem$CommandTypes GM_OBELISK_LIST_EXCLUDING_CHESTS = new SFChatProxyForObeliskSystem$CommandTypes("GM_OBELISK_LIST_EXCLUDING_CHESTS", 3);
    public static final /* enum */ SFChatProxyForObeliskSystem$CommandTypes GM_OBELISK_LIST_UNCLAIMED_ALTAR_OBELISKS = new SFChatProxyForObeliskSystem$CommandTypes("GM_OBELISK_LIST_UNCLAIMED_ALTAR_OBELISKS", 4);
    public static final /* enum */ SFChatProxyForObeliskSystem$CommandTypes GM_OBELISK_PURGE_UNCLAIMED_ALTAR_OBELISKS = new SFChatProxyForObeliskSystem$CommandTypes("GM_OBELISK_PURGE_UNCLAIMED_ALTAR_OBELISKS", 5);
    private static final /* synthetic */ SFChatProxyForObeliskSystem$CommandTypes[] kfi;

    public static SFChatProxyForObeliskSystem$CommandTypes[] values() {
        return (SFChatProxyForObeliskSystem$CommandTypes[])kfi.clone();
    }

    public static SFChatProxyForObeliskSystem$CommandTypes valueOf(String string) {
        return Enum.valueOf(SFChatProxyForObeliskSystem$CommandTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFChatProxyForObeliskSystem$CommandTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFChatProxyForObeliskSystem$CommandTypes[] dva() {
        return new SFChatProxyForObeliskSystem$CommandTypes[]{GM_OBELISK_LIST_ALL, GM_OBELISK_LIST_PENDING_SPAWN, GM_OBELISK_LIST_SPAWNED_CHESTS, GM_OBELISK_LIST_EXCLUDING_CHESTS, GM_OBELISK_LIST_UNCLAIMED_ALTAR_OBELISKS, GM_OBELISK_PURGE_UNCLAIMED_ALTAR_OBELISKS};
    }

    static {
        kfi = SFChatProxyForObeliskSystem$CommandTypes.dva();
    }
}

