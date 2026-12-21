// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;
import spenefett.gamelogic.framework.object.ai.monster.manager.SFAIChatManager;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatMessageTarget;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.chat.SFChatEntryConfig;
import spenefett.util.SFGamelogicInfo;

public class bko {
    Random cba = new Random();
    private static final nlg[] ksn = new nlg[0];

    public nlg aaa(SFChatEntryConfig sFChatEntryConfig, nlg[] nlgArray) {
        assert (sFChatEntryConfig != null);
        if (sFChatEntryConfig.Strings == null) {
            return new nmc("");
        }
        int n = this.cba.nextInt(sFChatEntryConfig.Strings.length);
        nhl nhl2 = new nhl(sFChatEntryConfig.Strings[n].Value, sFChatEntryConfig.ParameterCount);
        if (nlgArray == null) {
            nlgArray = ksn;
        }
        return ((nhi)nhl2).aad(nlgArray);
    }

    public nlg aaa(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, int n, nlg[] nlgArray) {
        String string = "(unhandled) Type=" + String.valueOf((Object)sFChatConstants$ChatNotificationType) + " SubType=" + n;
        if (nlgArray != null) {
            string = string + " Parameters=";
            int n2 = nlgArray.length;
            for (int i = 0; i < n2; ++i) {
                if (i > 0) {
                    string = string + ", ";
                }
                string = string + "[" + nlgArray[i].fjh() + "]";
            }
        }
        return new nly(string);
    }

    public SFChatEntryConfig aaa(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, int n) {
        SFChatEntryConfig sFChatEntryConfig = SFGamelogicInfo.sdi();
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
            case NOTIFICATION_QUEST_TAB_MEDITATION_REWARD: 
            case NOTIFICATION_TASK_TAB_TASK_UNLOCKED: 
            case NOTIFICATION_TASK_TAB_STAGE_COMPLETED: 
            case NOTIFICATION_TASK_TAB_TASK_COMPLETED: 
            case NOTIFICATION_TASK_TAB_REWARD: 
            case NOTIFICATION_TASK_TAB_MEDITATION_REWARD: 
            case NOTIFICATION_TASK_TAB_TASK_RESET: 
            case NOTIFICATION_TASK_TAB_TASK_RARE_REWARD: 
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
            case NOTIFICATION_PARTY_INVITATION: 
            case NOTIFICATION_PARTY_MERGE_INVITATION: 
            case NOTIFICATION_DUEL_INVITATION: {
                string = SFChatConstants$ChatNotificationType.values()[n].toString();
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
            case NOTIFICATION_AI_TALK_COMBAT_SURPRISE: 
            case NOTIFICATION_AI_ENTERED_CHAMPION_SPAWN: 
            case NOTIFICATION_AI_BEGIN_CHAMPION_STAGE: {
                string = SFAIChatManager.arq(n);
                if (sFChatEntryConfig2.getChild(string) != null) break;
                string = SFAIChatManager.arr(n);
                break;
            }
            case NOTIFICATION_CHAT_IGNORED: {
                string = SFChatConstants$ChatMessageTarget.getValue(n).toString();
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

