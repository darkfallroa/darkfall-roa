// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

final class SFChatProxyForMiddleware$CommandTypes
extends Enum {
    public static final /* enum */ SFChatProxyForMiddleware$CommandTypes SETLOGLEVEL = new SFChatProxyForMiddleware$CommandTypes("SETLOGLEVEL", 0);
    public static final /* enum */ SFChatProxyForMiddleware$CommandTypes SETPROXYDEBUGLEVEL = new SFChatProxyForMiddleware$CommandTypes("SETPROXYDEBUGLEVEL", 1);
    public static final /* enum */ SFChatProxyForMiddleware$CommandTypes SETPROXYASSERTS = new SFChatProxyForMiddleware$CommandTypes("SETPROXYASSERTS", 2);
    public static final /* enum */ SFChatProxyForMiddleware$CommandTypes SETLOGINREQUIREMENT = new SFChatProxyForMiddleware$CommandTypes("SETLOGINREQUIREMENT", 3);
    public static final /* enum */ SFChatProxyForMiddleware$CommandTypes DISCONNECTCLIENTS = new SFChatProxyForMiddleware$CommandTypes("DISCONNECTCLIENTS", 4);
    public static final /* enum */ SFChatProxyForMiddleware$CommandTypes SHOWOPENFILES = new SFChatProxyForMiddleware$CommandTypes("SHOWOPENFILES", 5);
    public static final /* enum */ SFChatProxyForMiddleware$CommandTypes MEMORYSTATS = new SFChatProxyForMiddleware$CommandTypes("MEMORYSTATS", 6);
    public static final /* enum */ SFChatProxyForMiddleware$CommandTypes SETTIMESOURCE = new SFChatProxyForMiddleware$CommandTypes("SETTIMESOURCE", 7);
    public static final /* enum */ SFChatProxyForMiddleware$CommandTypes SETTIMEDRIFTRATE = new SFChatProxyForMiddleware$CommandTypes("SETTIMEDRIFTRATE", 8);
    public static final /* enum */ SFChatProxyForMiddleware$CommandTypes SETFILETHREADPRIO = new SFChatProxyForMiddleware$CommandTypes("SETFILETHREADPRIO", 9);
    public static final /* enum */ SFChatProxyForMiddleware$CommandTypes SETMAINTHREADPRIO = new SFChatProxyForMiddleware$CommandTypes("SETMAINTHREADPRIO", 10);
    public static final /* enum */ SFChatProxyForMiddleware$CommandTypes STARTUTILS = new SFChatProxyForMiddleware$CommandTypes("STARTUTILS", 11);
    public static final /* enum */ SFChatProxyForMiddleware$CommandTypes STOPUTILS = new SFChatProxyForMiddleware$CommandTypes("STOPUTILS", 12);
    private static final /* synthetic */ SFChatProxyForMiddleware$CommandTypes[] kfd;

    public static SFChatProxyForMiddleware$CommandTypes[] values() {
        return (SFChatProxyForMiddleware$CommandTypes[])kfd.clone();
    }

    public static SFChatProxyForMiddleware$CommandTypes valueOf(String string) {
        return Enum.valueOf(SFChatProxyForMiddleware$CommandTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFChatProxyForMiddleware$CommandTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFChatProxyForMiddleware$CommandTypes[] duz() {
        return new SFChatProxyForMiddleware$CommandTypes[]{SETLOGLEVEL, SETPROXYDEBUGLEVEL, SETPROXYASSERTS, SETLOGINREQUIREMENT, DISCONNECTCLIENTS, SHOWOPENFILES, MEMORYSTATS, SETTIMESOURCE, SETTIMEDRIFTRATE, SETFILETHREADPRIO, SETMAINTHREADPRIO, STARTUTILS, STOPUTILS};
    }

    static {
        kfd = SFChatProxyForMiddleware$CommandTypes.duz();
    }
}

