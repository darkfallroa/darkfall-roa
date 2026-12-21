// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

final class SFChatProxyForSubscription$CommandTypes
extends Enum {
    public static final /* enum */ SFChatProxyForSubscription$CommandTypes SUBSCRIPTION_DUMP_STATE = new SFChatProxyForSubscription$CommandTypes("SUBSCRIPTION_DUMP_STATE", 0);
    public static final /* enum */ SFChatProxyForSubscription$CommandTypes SUBSCRIPTION_PRINT_IGNORED_UPDATE_PROPERTYIDS = new SFChatProxyForSubscription$CommandTypes("SUBSCRIPTION_PRINT_IGNORED_UPDATE_PROPERTYIDS", 1);
    public static final /* enum */ SFChatProxyForSubscription$CommandTypes SUBSCRIPTION_PRINT_STATEOBJECT = new SFChatProxyForSubscription$CommandTypes("SUBSCRIPTION_PRINT_STATEOBJECT", 2);
    public static final /* enum */ SFChatProxyForSubscription$CommandTypes SUBSCRIPTION_PRINT_SUBSCRIBER = new SFChatProxyForSubscription$CommandTypes("SUBSCRIPTION_PRINT_SUBSCRIBER", 3);
    public static final /* enum */ SFChatProxyForSubscription$CommandTypes SUBSCRIPTION_PRINT_SUBSCRIPTION = new SFChatProxyForSubscription$CommandTypes("SUBSCRIPTION_PRINT_SUBSCRIPTION", 4);
    public static final /* enum */ SFChatProxyForSubscription$CommandTypes SUBSCRIPTION_PRINT_SUBSCRIPTIONS_NOT_YET_CREATED = new SFChatProxyForSubscription$CommandTypes("SUBSCRIPTION_PRINT_SUBSCRIPTIONS_NOT_YET_CREATED", 5);
    public static final /* enum */ SFChatProxyForSubscription$CommandTypes SUBSCRIPTION_PRINT_SUPPRESSED_UPDATE_PROPERTYIDS = new SFChatProxyForSubscription$CommandTypes("SUBSCRIPTION_PRINT_SUPPRESSED_UPDATE_PROPERTYIDS", 6);
    private static final /* synthetic */ SFChatProxyForSubscription$CommandTypes[] kqc;

    public static SFChatProxyForSubscription$CommandTypes[] values() {
        return (SFChatProxyForSubscription$CommandTypes[])kqc.clone();
    }

    public static SFChatProxyForSubscription$CommandTypes valueOf(String string) {
        return Enum.valueOf(SFChatProxyForSubscription$CommandTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFChatProxyForSubscription$CommandTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFChatProxyForSubscription$CommandTypes[] dwi() {
        return new SFChatProxyForSubscription$CommandTypes[]{SUBSCRIPTION_DUMP_STATE, SUBSCRIPTION_PRINT_IGNORED_UPDATE_PROPERTYIDS, SUBSCRIPTION_PRINT_STATEOBJECT, SUBSCRIPTION_PRINT_SUBSCRIBER, SUBSCRIPTION_PRINT_SUBSCRIPTION, SUBSCRIPTION_PRINT_SUBSCRIPTIONS_NOT_YET_CREATED, SUBSCRIPTION_PRINT_SUPPRESSED_UPDATE_PROPERTYIDS};
    }

    static {
        kqc = SFChatProxyForSubscription$CommandTypes.dwi();
    }
}

