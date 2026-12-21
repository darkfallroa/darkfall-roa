// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.chat.SFChatHighlightLevel;
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;
import spenefett.gui.darkfall.chat.SFChatUIConfig$ScrollerLocation;

class buf {
    static final /* synthetic */ int[] cRp;
    static final /* synthetic */ int[] cRq;
    static final /* synthetic */ int[] cRr;

    static {
        cRr = new int[SFChatHighlightLevel.values().length];
        try {
            buf.cRr[SFChatHighlightLevel.LEVEL_HIGH.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRr[SFChatHighlightLevel.LEVEL_MEDIUM.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRr[SFChatHighlightLevel.LEVEL_LOW.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRr[SFChatHighlightLevel.LEVEL_NONE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        cRq = new int[SFChatUIConfig$ScrollerLocation.values().length];
        try {
            buf.cRq[SFChatUIConfig$ScrollerLocation.TopLeft.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRq[SFChatUIConfig$ScrollerLocation.TopCenter.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRq[SFChatUIConfig$ScrollerLocation.TopRight.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRq[SFChatUIConfig$ScrollerLocation.UpperLeft.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRq[SFChatUIConfig$ScrollerLocation.UpperCenter.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRq[SFChatUIConfig$ScrollerLocation.UpperRight.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRq[SFChatUIConfig$ScrollerLocation.MiddleLeft.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRq[SFChatUIConfig$ScrollerLocation.MiddleCenter.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRq[SFChatUIConfig$ScrollerLocation.MiddleRight.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRq[SFChatUIConfig$ScrollerLocation.LowerLeft.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRq[SFChatUIConfig$ScrollerLocation.LowerCenter.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRq[SFChatUIConfig$ScrollerLocation.LowerRight.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRq[SFChatUIConfig$ScrollerLocation.BottomLeft.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRq[SFChatUIConfig$ScrollerLocation.BottomCenter.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRq[SFChatUIConfig$ScrollerLocation.BottomRight.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        cRp = new int[SFChatUIConfig$ChatOption.values().length];
        try {
            buf.cRp[SFChatUIConfig$ChatOption.GlobalEnterDeactivatesInGameMode.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRp[SFChatUIConfig$ChatOption.GlobalEnterDeactivatesInGUIMode.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRp[SFChatUIConfig$ChatOption.GlobalHistoryLength.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRp[SFChatUIConfig$ChatOption.GlobalHistoryAge.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRp[SFChatUIConfig$ChatOption.GlobalLogging.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRp[SFChatUIConfig$ChatOption.GlobalSmallScrollerLocation.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRp[SFChatUIConfig$ChatOption.GlobalMediumScrollerLocation.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRp[SFChatUIConfig$ChatOption.GlobalLargeScrollerLocation.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRp[SFChatUIConfig$ChatOption.GlobalHighlightHighColorName.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRp[SFChatUIConfig$ChatOption.GlobalHighlightMediumColorName.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRp[SFChatUIConfig$ChatOption.GlobalHighlightLowColorName.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRp[SFChatUIConfig$ChatOption.GlobalMaxRememberedDetachedViews.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRp[SFChatUIConfig$ChatOption.GlobalTimestamps.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRp[SFChatUIConfig$ChatOption.GlobalSecondsInTimestamps.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRp[SFChatUIConfig$ChatOption.WindowAutoShowOnAttach.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRp[SFChatUIConfig$ChatOption.WindowMaxHighlightLevel.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRp[SFChatUIConfig$ChatOption.WindowAffectedByMainMenu.ordinal()] = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRp[SFChatUIConfig$ChatOption.ViewAutoAttachOnChange.ordinal()] = 18;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRp[SFChatUIConfig$ChatOption.ViewAutoAttachOnHighlightRaise.ordinal()] = 19;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRp[SFChatUIConfig$ChatOption.ViewMaxHighlightLevel.ordinal()] = 20;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRp[SFChatUIConfig$ChatOption.ViewMaxHistoryLength.ordinal()] = 21;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRp[SFChatUIConfig$ChatOption.ViewMaxHistoryAge.ordinal()] = 22;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buf.cRp[SFChatUIConfig$ChatOption.ViewRedisplayHistory.ordinal()] = 23;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

