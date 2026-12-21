// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.chat;

public final class SFChatUIConfig$ChatOption
extends Enum {
    public static final /* enum */ SFChatUIConfig$ChatOption GlobalEnterDeactivatesInGameMode = new SFChatUIConfig$ChatOption("GlobalEnterDeactivatesInGameMode", 0);
    public static final /* enum */ SFChatUIConfig$ChatOption GlobalEnterDeactivatesInGUIMode = new SFChatUIConfig$ChatOption("GlobalEnterDeactivatesInGUIMode", 1);
    public static final /* enum */ SFChatUIConfig$ChatOption GlobalHistoryLength = new SFChatUIConfig$ChatOption("GlobalHistoryLength", 2);
    public static final /* enum */ SFChatUIConfig$ChatOption GlobalHistoryAge = new SFChatUIConfig$ChatOption("GlobalHistoryAge", 3);
    public static final /* enum */ SFChatUIConfig$ChatOption GlobalLogging = new SFChatUIConfig$ChatOption("GlobalLogging", 4);
    public static final /* enum */ SFChatUIConfig$ChatOption GlobalSmallScrollerLocation = new SFChatUIConfig$ChatOption("GlobalSmallScrollerLocation", 5);
    public static final /* enum */ SFChatUIConfig$ChatOption GlobalMediumScrollerLocation = new SFChatUIConfig$ChatOption("GlobalMediumScrollerLocation", 6);
    public static final /* enum */ SFChatUIConfig$ChatOption GlobalLargeScrollerLocation = new SFChatUIConfig$ChatOption("GlobalLargeScrollerLocation", 7);
    public static final /* enum */ SFChatUIConfig$ChatOption GlobalHighlightHighColorName = new SFChatUIConfig$ChatOption("GlobalHighlightHighColorName", 8);
    public static final /* enum */ SFChatUIConfig$ChatOption GlobalHighlightMediumColorName = new SFChatUIConfig$ChatOption("GlobalHighlightMediumColorName", 9);
    public static final /* enum */ SFChatUIConfig$ChatOption GlobalHighlightLowColorName = new SFChatUIConfig$ChatOption("GlobalHighlightLowColorName", 10);
    public static final /* enum */ SFChatUIConfig$ChatOption GlobalMaxRememberedDetachedViews = new SFChatUIConfig$ChatOption("GlobalMaxRememberedDetachedViews", 11);
    public static final /* enum */ SFChatUIConfig$ChatOption GlobalTimestamps = new SFChatUIConfig$ChatOption("GlobalTimestamps", 12);
    public static final /* enum */ SFChatUIConfig$ChatOption GlobalSecondsInTimestamps = new SFChatUIConfig$ChatOption("GlobalSecondsInTimestamps", 13);
    public static final /* enum */ SFChatUIConfig$ChatOption GlobalOverheadChat = new SFChatUIConfig$ChatOption("GlobalOverheadChat", 14);
    public static final /* enum */ SFChatUIConfig$ChatOption GlobalOverheadChatSeconds = new SFChatUIConfig$ChatOption("GlobalOverheadChatSeconds", 15);
    public static final /* enum */ SFChatUIConfig$ChatOption GlobalOverheadChatOpacity = new SFChatUIConfig$ChatOption("GlobalOverheadChatOpacity", 16);
    public static final /* enum */ SFChatUIConfig$ChatOption WindowAutoShowOnAttach = new SFChatUIConfig$ChatOption("WindowAutoShowOnAttach", 17);
    public static final /* enum */ SFChatUIConfig$ChatOption WindowMaxHighlightLevel = new SFChatUIConfig$ChatOption("WindowMaxHighlightLevel", 18);
    public static final /* enum */ SFChatUIConfig$ChatOption WindowAffectedByMainMenu = new SFChatUIConfig$ChatOption("WindowAffectedByMainMenu", 19);
    public static final /* enum */ SFChatUIConfig$ChatOption ViewAutoAttachOnChange = new SFChatUIConfig$ChatOption("ViewAutoAttachOnChange", 20);
    public static final /* enum */ SFChatUIConfig$ChatOption ViewAutoAttachOnHighlightRaise = new SFChatUIConfig$ChatOption("ViewAutoAttachOnHighlightRaise", 21);
    public static final /* enum */ SFChatUIConfig$ChatOption ViewMaxHighlightLevel = new SFChatUIConfig$ChatOption("ViewMaxHighlightLevel", 22);
    public static final /* enum */ SFChatUIConfig$ChatOption ViewMaxHistoryLength = new SFChatUIConfig$ChatOption("ViewMaxHistoryLength", 23);
    public static final /* enum */ SFChatUIConfig$ChatOption ViewMaxHistoryAge = new SFChatUIConfig$ChatOption("ViewMaxHistoryAge", 24);
    public static final /* enum */ SFChatUIConfig$ChatOption ViewRedisplayHistory = new SFChatUIConfig$ChatOption("ViewRedisplayHistory", 25);
    public static final /* enum */ SFChatUIConfig$ChatOption ViewShowCategoryPrefix = new SFChatUIConfig$ChatOption("ViewShowCategoryPrefix", 26);
    public static final /* enum */ SFChatUIConfig$ChatOption ViewRestrictChannelsToTab = new SFChatUIConfig$ChatOption("ViewRestrictChannelsToTab", 27);
    public static final SFChatUIConfig$ChatOption[] VALUES;
    private static final /* synthetic */ SFChatUIConfig$ChatOption[] apdb;

    public static SFChatUIConfig$ChatOption[] values() {
        return (SFChatUIConfig$ChatOption[])apdb.clone();
    }

    public static SFChatUIConfig$ChatOption valueOf(String string) {
        return Enum.valueOf(SFChatUIConfig$ChatOption.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFChatUIConfig$ChatOption() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFChatUIConfig$ChatOption[] mse() {
        return new SFChatUIConfig$ChatOption[]{GlobalEnterDeactivatesInGameMode, GlobalEnterDeactivatesInGUIMode, GlobalHistoryLength, GlobalHistoryAge, GlobalLogging, GlobalSmallScrollerLocation, GlobalMediumScrollerLocation, GlobalLargeScrollerLocation, GlobalHighlightHighColorName, GlobalHighlightMediumColorName, GlobalHighlightLowColorName, GlobalMaxRememberedDetachedViews, GlobalTimestamps, GlobalSecondsInTimestamps, GlobalOverheadChat, GlobalOverheadChatSeconds, GlobalOverheadChatOpacity, WindowAutoShowOnAttach, WindowMaxHighlightLevel, WindowAffectedByMainMenu, ViewAutoAttachOnChange, ViewAutoAttachOnHighlightRaise, ViewMaxHighlightLevel, ViewMaxHistoryLength, ViewMaxHistoryAge, ViewRedisplayHistory, ViewShowCategoryPrefix, ViewRestrictChannelsToTab};
    }

    static {
        apdb = SFChatUIConfig$ChatOption.mse();
        VALUES = SFChatUIConfig$ChatOption.values();
    }
}

