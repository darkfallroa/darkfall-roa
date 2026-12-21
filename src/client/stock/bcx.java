// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class bcx {
    public static final /* synthetic */ int[] iks;

    static {
        iks = new int[SFChatConstants$ChatNotificationType.values().length];
        try {
            bcx.iks[SFChatConstants$ChatNotificationType.NOTIFICATION_AI_ONSCREEN_LARGE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcx.iks[SFChatConstants$ChatNotificationType.NOTIFICATION_AI_ONSCREEN_SMALL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcx.iks[SFChatConstants$ChatNotificationType.NOTIFICATION_AI_TALK_SYSTEM.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcx.iks[SFChatConstants$ChatNotificationType.NOTIFICATION_AI_BEGIN_CHAMPION_STAGE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

