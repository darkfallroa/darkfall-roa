// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatMessageTarget;

class qry {
    static final /* synthetic */ int[] aojs;

    static {
        aojs = new int[SFChatConstants$ChatMessageTarget.values().length];
        try {
            qry.aojs[SFChatConstants$ChatMessageTarget.CHATTARGET_ADMIN.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qry.aojs[SFChatConstants$ChatMessageTarget.CHATTARGET_AREA.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qry.aojs[SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qry.aojs[SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN_OFFICERS.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qry.aojs[SFChatConstants$ChatMessageTarget.CHATTARGET_GLOBAL.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qry.aojs[SFChatConstants$ChatMessageTarget.CHATTARGET_GM.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qry.aojs[SFChatConstants$ChatMessageTarget.CHATTARGET_GM_HELP.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qry.aojs[SFChatConstants$ChatMessageTarget.CHATTARGET_GM_REPORT.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qry.aojs[SFChatConstants$ChatMessageTarget.CHATTARGET_MGM.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qry.aojs[SFChatConstants$ChatMessageTarget.CHATTARGET_NODE.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qry.aojs[SFChatConstants$ChatMessageTarget.CHATTARGET_PARTY.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qry.aojs[SFChatConstants$ChatMessageTarget.CHATTARGET_USER.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qry.aojs[SFChatConstants$ChatMessageTarget.CHATTARGET_RACE.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qry.aojs[SFChatConstants$ChatMessageTarget.CHATTARGET_RACE_ALLIANCE.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qry.aojs[SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN_ALLIANCE.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qry.aojs[SFChatConstants$ChatMessageTarget.CHATTARGET_NEWPLAYERS.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qry.aojs[SFChatConstants$ChatMessageTarget.CHATTARGET_TRADE.ordinal()] = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qry.aojs[SFChatConstants$ChatMessageTarget.CHATTARGET_RECRUITMENT.ordinal()] = 18;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qry.aojs[SFChatConstants$ChatMessageTarget.CHATTARGET_GM_EVENTS.ordinal()] = 19;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qry.aojs[SFChatConstants$ChatMessageTarget.CHATTARGET_CHAOS.ordinal()] = 20;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qry.aojs[SFChatConstants$ChatMessageTarget.CHATTARGET_RACE_HUMAN.ordinal()] = 21;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qry.aojs[SFChatConstants$ChatMessageTarget.CHATTARGET_RACE_DWARF.ordinal()] = 22;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qry.aojs[SFChatConstants$ChatMessageTarget.CHATTARGET_RACE_MIRDAIN.ordinal()] = 23;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qry.aojs[SFChatConstants$ChatMessageTarget.CHATTARGET_RACE_ORK.ordinal()] = 24;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qry.aojs[SFChatConstants$ChatMessageTarget.CHATTARGET_RACE_MAHIRIM.ordinal()] = 25;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qry.aojs[SFChatConstants$ChatMessageTarget.CHATTARGET_RACE_ALFAR.ordinal()] = 26;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qry.aojs[SFChatConstants$ChatMessageTarget.CHATTARGET_RACE_ALLIANCE_MDH.ordinal()] = 27;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qry.aojs[SFChatConstants$ChatMessageTarget.CHATTARGET_RACE_ALLIANCE_MO.ordinal()] = 28;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qry.aojs[SFChatConstants$ChatMessageTarget.CHATTARGET_RACE_ALLIANCE_ARA.ordinal()] = 29;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qry.aojs[SFChatConstants$ChatMessageTarget.CHATTARGET_TRADE_EVIL.ordinal()] = 30;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qry.aojs[SFChatConstants$ChatMessageTarget.CHATTARGET_AREA_EVIL.ordinal()] = 31;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qry.aojs[SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN_FROM_ALLIANCE.ordinal()] = 32;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qry.aojs[SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN_NAME.ordinal()] = 33;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qry.aojs[SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN_KILLS.ordinal()] = 34;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qry.aojs[SFChatConstants$ChatMessageTarget.CHATTARGET_PARTY_KILLS.ordinal()] = 35;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

