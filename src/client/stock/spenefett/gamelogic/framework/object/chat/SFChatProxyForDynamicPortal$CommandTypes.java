// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

final class SFChatProxyForDynamicPortal$CommandTypes
extends Enum {
    public static final /* enum */ SFChatProxyForDynamicPortal$CommandTypes PORTAL_CREATE = new SFChatProxyForDynamicPortal$CommandTypes("PORTAL_CREATE", 0);
    public static final /* enum */ SFChatProxyForDynamicPortal$CommandTypes PORTAL_DESTROY = new SFChatProxyForDynamicPortal$CommandTypes("PORTAL_DESTROY", 1);
    private static final /* synthetic */ SFChatProxyForDynamicPortal$CommandTypes[] kam;

    public static SFChatProxyForDynamicPortal$CommandTypes[] values() {
        return (SFChatProxyForDynamicPortal$CommandTypes[])kam.clone();
    }

    public static SFChatProxyForDynamicPortal$CommandTypes valueOf(String string) {
        return Enum.valueOf(SFChatProxyForDynamicPortal$CommandTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFChatProxyForDynamicPortal$CommandTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFChatProxyForDynamicPortal$CommandTypes[] dtl() {
        return new SFChatProxyForDynamicPortal$CommandTypes[]{PORTAL_CREATE, PORTAL_DESTROY};
    }

    static {
        kam = SFChatProxyForDynamicPortal$CommandTypes.dtl();
    }
}

