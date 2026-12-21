// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.manager.SFAIChatManager$SFAIChatParameters;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class grg {
    public static final /* synthetic */ int[] hBM;
    static final /* synthetic */ int[] hoA;

    static {
        hoA = new int[SFChatConstants$ChatNotificationType.values().length];
        try {
            grg.hoA[SFChatConstants$ChatNotificationType.NOTIFICATION_AI_ONSCREEN_LARGE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            grg.hoA[SFChatConstants$ChatNotificationType.NOTIFICATION_AI_ONSCREEN_SMALL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            grg.hoA[SFChatConstants$ChatNotificationType.NOTIFICATION_AI_TALK_SYSTEM.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        hBM = new int[SFAIChatManager$SFAIChatParameters.values().length];
        try {
            grg.hBM[SFAIChatManager$SFAIChatParameters.MONSTER_NAME.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            grg.hBM[SFAIChatManager$SFAIChatParameters.PLAYER_FIRST_NAME.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            grg.hBM[SFAIChatManager$SFAIChatParameters.PLAYER_LAST_NAME.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            grg.hBM[SFAIChatManager$SFAIChatParameters.PLAYER_RACE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            grg.hBM[SFAIChatManager$SFAIChatParameters.PLAYER_GENDER.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

