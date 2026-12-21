// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatMessageTarget;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.chat.SFChatEntryConfig;

public class fuo {
    Random cmN = new Random();
    private static final hbe[] eoZ = new hbe[0];

    public hbe a(SFChatEntryConfig sFChatEntryConfig, hbe[] hbeArray) {
        assert (sFChatEntryConfig != null);
        if (sFChatEntryConfig.Strings == null) {
            return new fsj("");
        }
        int n2 = this.cmN.nextInt(sFChatEntryConfig.Strings.length);
        ggd ggd2 = new ggd(sFChatEntryConfig.Strings[n2].Value, sFChatEntryConfig.ParameterCount);
        if (hbeArray == null) {
            hbeArray = eoZ;
        }
        return ((aky)ggd2).a(hbeArray);
    }

    public hbe a(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, int n2, hbe[] hbeArray) {
        String string = "(unhandled) Type=" + (Object)((Object)sFChatConstants$ChatNotificationType) + " SubType=" + n2;
        if (hbeArray != null) {
            string = string + " Parameters=";
            int n3 = hbeArray.length;
            for (int i2 = 0; i2 < n3; ++i2) {
                if (i2 > 0) {
                    string = string + ", ";
                }
                string = string + "[" + hbeArray[i2].h() + "]";
            }
        }
        return new lns(string);
    }

    public SFChatEntryConfig a(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, int n2) {
        SFChatEntryConfig sFChatEntryConfig = hsj.bwt();
        SFChatEntryConfig sFChatEntryConfig2 = sFChatEntryConfig.getChild((Object)sFChatConstants$ChatNotificationType);
        if (sFChatEntryConfig2 == null) {
            return null;
        }
        String string = null;
        switch (sFChatConstants$ChatNotificationType) {
            case NOTIFICATION_QUEST_TAB_SOURCE_PLAYER_QUEST_ALREADY_ACTIVE: 
            case NOTIFICATION_ONLY_ON_SCREEN_SUB_QUEST_STARTS: 
            case NOTIFICATION_QUEST_TAB_SUB_QUEST_ENDS: 
            case NOTIFICATION_QUEST_TAB_COMPLEX_QUEST_STARTS: 
            case NOTIFICATION_QUEST_TAB_COMPLEX_QUEST_ENDS: 
            case NOTIFICATION_QUEST_TAB_GENERIC_COMPLEX_QUEST_COMPLETED: 
            case NOTIFICATION_QUEST_TAB_COMPLEX_QUESTS_UNLOCKED: 
            case NOTIFICATION_QUEST_TAB_PUT_OBJECTS_IN_BACKPACK: 
            case NOTIFICATION_QUEST_TAB_SURVIVAL_QUEST_FAILED: 
            case NOTIFICATION_QUEST_TAB_TIME_LIMIT_QUEST_FAILED: 
            case NOTIFICATION_QUEST_TAB_SOURCE_PLAYER_ALREADY_HAVE_A_HIGHSCORE_QUEST_ACTIVE: 
            case NOTIFICATION_QUEST_TAB_QUEST_CANCELED: 
            case NOTIFICATION_QUEST_TAB_QUEST_TARGET_KILLED: 
            case NOTIFICATION_QUEST_TAB_QUEST_USED_SKILL_ON_TARGETS: 
            case NOTIFICATION_QUEST_TAB_QUEST_OBJECT_GATHERED: 
            case NOTIFICATION_QUEST_TAB_QUEST_OBJECT_LOST: 
            case NOTIFICATION_QUEST_TAB_QUEST_OBJECT_CREATED: 
            case NOTIFICATION_QUEST_TAB_QUEST_FINISHED_TEXT: 
            case NOTIFICATION_QUEST_TAB_QUEST_NO_VALID: 
            case NOTIFICATION_QUEST_TAB_MAX_ACTIVE_QUESTS_NUMBER_REACHED: 
            case NOTIFICATION_QUEST_TAB_QUEST_HAS_TO_START_FROM_THE_BEGINNING: 
            case NOTIFICATION_QUEST_TAB_HIGHSCORE_QUEST_ENDED: 
            case NOTIFICATION_QUEST_TAB_HIGHSCORE_NO_REWARD: 
            case NOTIFICATION_QUEST_TAB_HIGHSCORE_ANOTHER_QUEST_TARGET_KILLED: 
            case NOTIFICATION_QUEST_TAB_HIGHSCORE_QUEST_TARGET_KILLED: 
            case NOTIFICATION_QUEST_TAB_QUEST_ACHIEVEMENT_EARNED: 
            case NOTIFICATION_QUEST_TAB_QUEST_ACHIEVEMENT_DISABLED: 
            case NOTIFICATION_QUEST_TAB_QUEST_ACHIEVEMENT_ACTIVATED: 
            case NOTIFICATION_QUEST_TAB_REWARD: 
            case NOTIFICATION_QUEST_TAB_REWARD_BONUS: 
            case NOTIFICATION_GENERIC_QUEST_MESSAGE_ERROR: 
            case NOTIFICATION_TARGET_PLAYER_ACCEPTED_QUEST_OFFER: 
            case NOTIFICATION_TARGET_PLAYER_DID_NOT_ACCEPT_QUEST_OFFER: 
            case NOTIFICATION_TARGET_PLAYER_DID_NOT_RESPOND_TO_OFFER: 
            case NOTIFICATION_YOU_DO_NOT_HAVE_ACTIVE_QUESTS: 
            case NOTIFICATION_YOU_ARE_NOT_A_MEMBER_IN_A_PARTY: 
            case NOTIFICATION_YOUR_PARTY_DOES_NOT_HAVE_ANY_MEMBERS: 
            case NOTIFICATION_YOU_CAN_NOT_OFFER_QUEST_TO_SELF: 
            case NOTIFICATION_PARTY_IS_NOT_CREATED_YET: 
            case NOTIFICATION_YOU_HAVE_ALREADY_A_PENDING_OFFER: 
            case NOTIFICATION_INVALID_QUEST_NAME: 
            case NOTIFICATION_ALREADY_A_PENDING_QUEST_OFFER_IN_PARTY: 
            case NOTIFICATION_YOU_ARE_IN_PLAYER_IGNORED_LIST: 
            case NOTIFICATION_TARGET_PLAYER_IS_NOT_LOGGED_IN: 
            case NOTIFICATION_TARGET_PLAYER_IS_NOT_A_MEMBER_IN_THIS_PARTY: 
            case NOTIFICATION_TARGET_PLAYER_QUEST_IS_ALREADY_ACTIVE: 
            case NOTIFICATION_TARGET_PLAYER_QUEST_IS_ALREADY_SOLVED: 
            case NOTIFICATION_TARGET_PLAYER_HAS_MAX_ACTIVE_QUESTS: 
            case NOTIFICATION_TARGET_PLAYER_ALREADY_HAVE_A_HIGHSCORE_QUEST_ACTIVE: 
            case NOTIFICATION_TARGET_PLAYER_ALREADY_HAVE_A_TIME_LIMIT_QUEST_ACTIVE: 
            case NOTIFICATION_TARGET_PLAYER_HAS_NOT_SOLVED_ENOUGH_QUESTS: 
            case NOTIFICATION_TARGET_PLAYER_HAS_NOT_SOLVED_ENOUGH_FACTION_QUESTS: 
            case NOTIFICATION_TARGET_PLAYER_DOES_NOT_MEET_REQS: 
            case NOTIFICATION_PLAYER_ALREAD_GETTING_A_QUEST: 
            case NOTIFICATION_PARTY_INVITATION: {
                string = SFChatConstants$ChatNotificationType.values()[n2].toString();
                break;
            }
            case NOTIFICATION_AI_TALK_SYSTEM: 
            case NOTIFICATION_AI_ONSCREEN_LARGE: 
            case NOTIFICATION_AI_ONSCREEN_SMALL: 
            case NOTIFICATION_AI_TALK_BEGINNING: 
            case NOTIFICATION_AI_TALK_COMBAT_WINNING: 
            case NOTIFICATION_AI_TALK_COMBAT_LOOSING: 
            case NOTIFICATION_AI_TALK_END: 
            case NOTIFICATION_AI_TALK_FLEEING: 
            case NOTIFICATION_AI_TALK_IDLE: 
            case NOTIFICATION_AI_TALK_COMBAT_SURPRISE: {
                string = dzo.pE(n2);
                if (sFChatEntryConfig2.getChild(string) != null) break;
                string = dzo.pF(n2);
                break;
            }
            case NOTIFICATION_CHAT_IGNORED: {
                string = SFChatConstants$ChatMessageTarget.getValue(n2).toString();
                break;
            }
        }
        if (string == null) {
            return sFChatEntryConfig2;
        }
        SFChatEntryConfig sFChatEntryConfig3 = sFChatEntryConfig2.getChild(string);
        if (sFChatEntryConfig3 == null) {
            return sFChatEntryConfig2;
        }
        return sFChatEntryConfig3;
    }
}

