// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

class bod {
    static final /* synthetic */ int[] lmp;

    static {
        lmp = new int[SFChatConstants$ChatNotificationType.values().length];
        try {
            bod.lmp[SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_LEFT_ALLIED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bod.lmp[SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_LEFT_ENEMY.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bod.lmp[SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_LEFT_NEUTRAL.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bod.lmp[SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_LEFT_ENEMY.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bod.lmp[SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_LEFT_NEUTRAL.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bod.lmp[SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_ENTERED_ALLIED.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bod.lmp[SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_ENTERED_NEUTRAL.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bod.lmp[SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_ENTERED_NEUTRAL.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bod.lmp[SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_ENTERED_ENEMY.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bod.lmp[SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_ENTERED_ENEMY.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

