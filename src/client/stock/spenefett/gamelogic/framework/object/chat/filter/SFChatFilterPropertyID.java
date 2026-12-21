// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat.filter;

public final class SFChatFilterPropertyID
extends Enum {
    public static final /* enum */ SFChatFilterPropertyID PrimaryTableName = new SFChatFilterPropertyID("PrimaryTableName", 0);
    public static final /* enum */ SFChatFilterPropertyID CurrentTableName = new SFChatFilterPropertyID("CurrentTableName", 1);
    public static final /* enum */ SFChatFilterPropertyID QueryTabCount = new SFChatFilterPropertyID("QueryTabCount", 2);
    public static final /* enum */ SFChatFilterPropertyID OwnName = new SFChatFilterPropertyID("OwnName", 3);
    public static final /* enum */ SFChatFilterPropertyID OwnFirstName = new SFChatFilterPropertyID("OwnFirstName", 4);
    public static final /* enum */ SFChatFilterPropertyID OwnLastName = new SFChatFilterPropertyID("OwnLastName", 5);
    public static final /* enum */ SFChatFilterPropertyID OwnRace = new SFChatFilterPropertyID("OwnRace", 6);
    public static final /* enum */ SFChatFilterPropertyID OwnGender = new SFChatFilterPropertyID("OwnGender", 7);
    public static final /* enum */ SFChatFilterPropertyID SystemNotificationType = new SFChatFilterPropertyID("SystemNotificationType", 8);
    public static final /* enum */ SFChatFilterPropertyID NotificationSubType = new SFChatFilterPropertyID("NotificationSubType", 9);
    public static final /* enum */ SFChatFilterPropertyID NotificationParam1 = new SFChatFilterPropertyID("NotificationParam1", 10);
    public static final /* enum */ SFChatFilterPropertyID NotificationParam2 = new SFChatFilterPropertyID("NotificationParam2", 11);
    public static final /* enum */ SFChatFilterPropertyID NotificationParam3 = new SFChatFilterPropertyID("NotificationParam3", 12);
    public static final /* enum */ SFChatFilterPropertyID FromName = new SFChatFilterPropertyID("FromName", 13);
    public static final /* enum */ SFChatFilterPropertyID FromFirstName = new SFChatFilterPropertyID("FromFirstName", 14);
    public static final /* enum */ SFChatFilterPropertyID FromLastName = new SFChatFilterPropertyID("FromLastName", 15);
    public static final /* enum */ SFChatFilterPropertyID ToName = new SFChatFilterPropertyID("ToName", 16);
    public static final /* enum */ SFChatFilterPropertyID ToFirstName = new SFChatFilterPropertyID("ToFirstName", 17);
    public static final /* enum */ SFChatFilterPropertyID ToLastName = new SFChatFilterPropertyID("ToLastName", 18);
    public static final /* enum */ SFChatFilterPropertyID ChatTarget = new SFChatFilterPropertyID("ChatTarget", 19);
    public static final /* enum */ SFChatFilterPropertyID TimeStamp = new SFChatFilterPropertyID("TimeStamp", 20);
    public static final /* enum */ SFChatFilterPropertyID SenderLocationName = new SFChatFilterPropertyID("SenderLocationName", 21);
    public static final /* enum */ SFChatFilterPropertyID SenderClanName = new SFChatFilterPropertyID("SenderClanName", 22);
    public static final /* enum */ SFChatFilterPropertyID SenderClanRank = new SFChatFilterPropertyID("SenderClanRank", 23);
    public static final /* enum */ SFChatFilterPropertyID SenderClanAccessLevel = new SFChatFilterPropertyID("SenderClanAccessLevel", 24);
    public static final /* enum */ SFChatFilterPropertyID DistanceToSender = new SFChatFilterPropertyID("DistanceToSender", 25);
    public static final /* enum */ SFChatFilterPropertyID Text = new SFChatFilterPropertyID("Text", 26);
    public static final /* enum */ SFChatFilterPropertyID ChatBucket = new SFChatFilterPropertyID("ChatBucket", 27);
    public static final /* enum */ SFChatFilterPropertyID OriginTabName = new SFChatFilterPropertyID("OriginTabName", 28);
    public static final /* enum */ SFChatFilterPropertyID Market = new SFChatFilterPropertyID("Market", 29);
    public static final /* enum */ SFChatFilterPropertyID DisplayTargets = new SFChatFilterPropertyID("DisplayTargets", 30);
    public static final /* enum */ SFChatFilterPropertyID DefaultWindow = new SFChatFilterPropertyID("DefaultWindow", 31);
    public static final /* enum */ SFChatFilterPropertyID HighlightLevel = new SFChatFilterPropertyID("HighlightLevel", 32);
    public static final /* enum */ SFChatFilterPropertyID BaseColor = new SFChatFilterPropertyID("BaseColor", 33);
    public static final /* enum */ SFChatFilterPropertyID StripColors = new SFChatFilterPropertyID("StripColors", 34);
    public static final /* enum */ SFChatFilterPropertyID StripControlCodes = new SFChatFilterPropertyID("StripControlCodes", 35);
    public static final /* enum */ SFChatFilterPropertyID DisplayText = new SFChatFilterPropertyID("DisplayText", 36);
    public static final /* enum */ SFChatFilterPropertyID UserString1 = new SFChatFilterPropertyID("UserString1", 37);
    public static final /* enum */ SFChatFilterPropertyID UserString2 = new SFChatFilterPropertyID("UserString2", 38);
    public static final /* enum */ SFChatFilterPropertyID UserString3 = new SFChatFilterPropertyID("UserString3", 39);
    private static final /* synthetic */ SFChatFilterPropertyID[] kuj;

    public static SFChatFilterPropertyID[] values() {
        return (SFChatFilterPropertyID[])kuj.clone();
    }

    public static SFChatFilterPropertyID valueOf(String string) {
        return Enum.valueOf(SFChatFilterPropertyID.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFChatFilterPropertyID() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFChatFilterPropertyID[] dwu() {
        return new SFChatFilterPropertyID[]{PrimaryTableName, CurrentTableName, QueryTabCount, OwnName, OwnFirstName, OwnLastName, OwnRace, OwnGender, SystemNotificationType, NotificationSubType, NotificationParam1, NotificationParam2, NotificationParam3, FromName, FromFirstName, FromLastName, ToName, ToFirstName, ToLastName, ChatTarget, TimeStamp, SenderLocationName, SenderClanName, SenderClanRank, SenderClanAccessLevel, DistanceToSender, Text, ChatBucket, OriginTabName, Market, DisplayTargets, DefaultWindow, HighlightLevel, BaseColor, StripColors, StripControlCodes, DisplayText, UserString1, UserString2, UserString3};
    }

    static {
        kuj = SFChatFilterPropertyID.dwu();
    }
}

