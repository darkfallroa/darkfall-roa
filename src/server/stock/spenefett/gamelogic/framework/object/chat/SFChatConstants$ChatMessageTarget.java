// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

public enum SFChatConstants$ChatMessageTarget {
    CHATTARGET_GLOBAL,
    CHATTARGET_NODE,
    CHATTARGET_AREA,
    CHATTARGET_USER,
    CHATTARGET_CLAN,
    CHATTARGET_CLAN_OFFICERS,
    CHATTARGET_PARTY,
    CHATTARGET_GM,
    CHATTARGET_GM_HELP,
    CHATTARGET_MGM,
    CHATTARGET_ADMIN,
    CHATTARGET_RACE,
    CHATTARGET_RACE_ALLIANCE,
    CHATTARGET_CLAN_ALLIANCE,
    CHATTARGET_CLAN_FROM_ALLIANCE,
    CHATTARGET_CLAN_NAME,
    CHATTARGET_GM_REPORT,
    CHATTARGET_TRADE,
    CHATTARGET_CLAN_KILLS,
    CHATTARGET_PARTY_KILLS,
    CHATTARGET_CHAOS;

    private static final SFChatConstants$ChatMessageTarget[] VALUES;

    public static SFChatConstants$ChatMessageTarget getValue(int n2) {
        if (!SFChatConstants$ChatMessageTarget.isOrdinalValid(n2)) {
            return null;
        }
        return VALUES[n2];
    }

    public static boolean isOrdinalValid(int n2) {
        return n2 >= 0 && n2 < VALUES.length;
    }

    static {
        VALUES = SFChatConstants$ChatMessageTarget.values();
    }
}

