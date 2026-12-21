// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

public enum SFChatConstants$ChatMessageTarget {
    CHATTARGET_GLOBAL,
    CHATTARGET_NODE,
    CHATTARGET_AREA,
    CHATTARGET_AREA_EVIL,
    CHATTARGET_USER,
    CHATTARGET_USER_EVIL,
    CHATTARGET_CLAN,
    CHATTARGET_CLAN_EVIL,
    CHATTARGET_CLAN_OFFICERS,
    CHATTARGET_CLAN_OFFICERS_EVIL,
    CHATTARGET_PARTY,
    CHATTARGET_PARTY_EVIL,
    CHATTARGET_GM,
    CHATTARGET_GM_HELP,
    CHATTARGET_MGM,
    CHATTARGET_ADMIN,
    CHATTARGET_RACE,
    CHATTARGET_RACE_ALLIANCE,
    CHATTARGET_CLAN_ALLIANCE,
    CHATTARGET_CLAN_ALLIANCE_EVIL,
    CHATTARGET_CLAN_FROM_ALLIANCE,
    CHATTARGET_CLAN_FROM_ALLIANCE_EVIL,
    CHATTARGET_CLAN_NAME,
    CHATTARGET_GM_REPORT,
    CHATTARGET_TRADE,
    CHATTARGET_TRADE_EVIL,
    CHATTARGET_CLAN_KILLS,
    CHATTARGET_PARTY_KILLS,
    CHATTARGET_CHAOS,
    CHATTARGET_NEWPLAYERS,
    CHATTARGET_GM_EVENTS,
    CHATTARGET_RACE_HUMAN,
    CHATTARGET_RACE_DWARF,
    CHATTARGET_RACE_MIRDAIN,
    CHATTARGET_RACE_ORK,
    CHATTARGET_RACE_MAHIRIM,
    CHATTARGET_RACE_ALFAR,
    CHATTARGET_RACE_ALLIANCE_MDH,
    CHATTARGET_RACE_ALLIANCE_MO,
    CHATTARGET_RACE_ALLIANCE_ARA,
    CHATTARGET_RECRUITMENT;

    private static final SFChatConstants$ChatMessageTarget[] VALUES;

    public boolean carriesSenderRace() {
        return !this.senderRaceFamilyLabel().isEmpty();
    }

    public String senderRaceFamilyLabel() {
        return switch (this.ordinal()) {
            case 16 -> "Race";
            case 17 -> "Race Alliance";
            case 28 -> "Chaos";
            case 24 -> "Trade";
            case 40 -> "Recruitment";
            default -> "";
        };
    }

    public static SFChatConstants$ChatMessageTarget getValue(int n) {
        if (!SFChatConstants$ChatMessageTarget.isOrdinalValid(n)) {
            return null;
        }
        return VALUES[n];
    }

    public static boolean isOrdinalValid(int n) {
        return n >= 0 && n < VALUES.length;
    }

    static {
        VALUES = SFChatConstants$ChatMessageTarget.values();
    }
}

