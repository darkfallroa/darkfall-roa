// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatMessageTarget;

public enum SFChatConstants$GMChannelSendType {
    RACE,
    RACE_ALLIANCE,
    CHAOS,
    TRADE,
    NEWPLAYERS;


    public SFChatConstants$ChatMessageTarget requestedTarget() {
        return switch (this.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> SFChatConstants$ChatMessageTarget.CHATTARGET_RACE;
            case 1 -> SFChatConstants$ChatMessageTarget.CHATTARGET_RACE_ALLIANCE;
            case 2 -> SFChatConstants$ChatMessageTarget.CHATTARGET_CHAOS;
            case 3 -> SFChatConstants$ChatMessageTarget.CHATTARGET_TRADE;
            case 4 -> SFChatConstants$ChatMessageTarget.CHATTARGET_NEWPLAYERS;
        };
    }

    public boolean requiresRace() {
        return this != NEWPLAYERS;
    }
}

