// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.session;

public enum SFContextConstants$ContextCommandTypes {
    OPEN_CLAN_ACCOUNT,
    OPEN_LOCAL_SAFE,
    OPEN_PERSONAL_ACCOUNT,
    INVITE_TO_CLAN,
    INVITE_TO_PARTY,
    START_PLAYER_TRADE,
    WHISPER_TO_PLAYER,
    BIND_TO_CITY,
    BUILD_CITY,
    UNSPAWN_OBJECT,
    PAY_HOUSE_TAXES,
    TRANSFER_HOUSE_TO_PLAYER,
    INVITE_PLAYER_TO_HOUSE;


    public static SFContextConstants$ContextCommandTypes getContextCommandType(int n2) {
        SFContextConstants$ContextCommandTypes[] sFContextConstants$ContextCommandTypesArray = SFContextConstants$ContextCommandTypes.values();
        if (n2 < 0 || n2 >= sFContextConstants$ContextCommandTypesArray.length) {
            dkh.c(5, "ContextCommandTypes", "getContextCommandType() Ordinal is invalid.");
            return null;
        }
        return sFContextConstants$ContextCommandTypesArray[n2];
    }
}

