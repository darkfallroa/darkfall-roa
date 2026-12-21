// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.chat.SFChatUICommand;
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;

class lqe {
    static final /* synthetic */ int[] lqX;
    static final /* synthetic */ int[] cRp;

    static {
        cRp = new int[SFChatUIConfig$ChatOption.values().length];
        try {
            lqe.cRp[SFChatUIConfig$ChatOption.GlobalSmallScrollerLocation.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lqe.cRp[SFChatUIConfig$ChatOption.GlobalMediumScrollerLocation.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lqe.cRp[SFChatUIConfig$ChatOption.GlobalLargeScrollerLocation.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lqe.cRp[SFChatUIConfig$ChatOption.GlobalTimestamps.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lqe.cRp[SFChatUIConfig$ChatOption.GlobalSecondsInTimestamps.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        lqX = new int[SFChatUICommand.values().length];
        try {
            lqe.lqX[SFChatUICommand.CHAT_CONFIGURE_GLOBAL.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lqe.lqX[SFChatUICommand.CHAT_CONFIGURE_TAB.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lqe.lqX[SFChatUICommand.CHAT_CONFIGURE_WINDOW.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lqe.lqX[SFChatUICommand.CHAT_RENAME_WINDOW.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

