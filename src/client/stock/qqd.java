// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.chat.SFChatUICommand;
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;

class qqd {
    static final /* synthetic */ int[] chbd;
    static final /* synthetic */ int[] chbe;

    static {
        chbe = new int[SFChatUIConfig$ChatOption.values().length];
        try {
            qqd.chbe[SFChatUIConfig$ChatOption.GlobalSmallScrollerLocation.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qqd.chbe[SFChatUIConfig$ChatOption.GlobalMediumScrollerLocation.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qqd.chbe[SFChatUIConfig$ChatOption.GlobalLargeScrollerLocation.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qqd.chbe[SFChatUIConfig$ChatOption.GlobalTimestamps.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qqd.chbe[SFChatUIConfig$ChatOption.GlobalSecondsInTimestamps.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        chbd = new int[SFChatUICommand.values().length];
        try {
            qqd.chbd[SFChatUICommand.CHAT_CONFIGURE_GLOBAL.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qqd.chbd[SFChatUICommand.CHAT_CONFIGURE_TAB.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qqd.chbd[SFChatUICommand.CHAT_CONFIGURE_WINDOW.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qqd.chbd[SFChatUICommand.CHAT_RENAME_WINDOW.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qqd.chbd[SFChatUICommand.GM_DYNAMIC_PORTALS.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qqd.chbd[SFChatUICommand.GM_PLAY_SOUND.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

