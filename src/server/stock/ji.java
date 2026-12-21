// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatProxyForSubscription$CommandTypes;

class ji {
    static final /* synthetic */ int[] oP;

    static {
        oP = new int[SFChatProxyForSubscription$CommandTypes.values().length];
        try {
            ji.oP[SFChatProxyForSubscription$CommandTypes.SUBSCRIPTION_DUMP_STATE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ji.oP[SFChatProxyForSubscription$CommandTypes.SUBSCRIPTION_PRINT_IGNORED_UPDATE_PROPERTYIDS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ji.oP[SFChatProxyForSubscription$CommandTypes.SUBSCRIPTION_PRINT_STATEOBJECT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ji.oP[SFChatProxyForSubscription$CommandTypes.SUBSCRIPTION_PRINT_SUBSCRIBER.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ji.oP[SFChatProxyForSubscription$CommandTypes.SUBSCRIPTION_PRINT_SUBSCRIPTION.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ji.oP[SFChatProxyForSubscription$CommandTypes.SUBSCRIPTION_PRINT_SUBSCRIPTIONS_NOT_YET_CREATED.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ji.oP[SFChatProxyForSubscription$CommandTypes.SUBSCRIPTION_PRINT_SUPPRESSED_UPDATE_PROPERTYIDS.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

