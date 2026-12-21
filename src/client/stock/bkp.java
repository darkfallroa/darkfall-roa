// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

class bkp {
    static final /* synthetic */ int[] ksp;

    static {
        ksp = new int[SFChatConstants$ChatNotificationType.values().length];
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_SOURCE_PLAYER_QUEST_ALREADY_ACTIVE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_SUB_QUEST_STARTS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_SUB_QUEST_ENDS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_COMPLEX_QUEST_STARTS.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_COMPLEX_QUEST_ENDS.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_GENERIC_COMPLEX_QUEST_COMPLETED.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_COMPLEX_QUESTS_UNLOCKED.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_PUT_OBJECTS_IN_BACKPACK.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_SURVIVAL_QUEST_FAILED.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_TIME_LIMIT_QUEST_FAILED.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_SOURCE_PLAYER_ALREADY_HAVE_A_HIGHSCORE_QUEST_ACTIVE.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_CANCELED.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_TARGET_KILLED.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_USED_SKILL_ON_TARGETS.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_OBJECT_GATHERED.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_OBJECT_LOST.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_OBJECT_CREATED.ordinal()] = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_FINISHED_TEXT.ordinal()] = 18;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_NO_VALID.ordinal()] = 19;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_MAX_ACTIVE_QUESTS_NUMBER_REACHED.ordinal()] = 20;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_HAS_TO_START_FROM_THE_BEGINNING.ordinal()] = 21;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_HIGHSCORE_QUEST_ENDED.ordinal()] = 22;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_HIGHSCORE_NO_REWARD.ordinal()] = 23;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_HIGHSCORE_ANOTHER_QUEST_TARGET_KILLED.ordinal()] = 24;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_HIGHSCORE_QUEST_TARGET_KILLED.ordinal()] = 25;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_ACHIEVEMENT_EARNED.ordinal()] = 26;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_ACHIEVEMENT_DISABLED.ordinal()] = 27;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_ACHIEVEMENT_ACTIVATED.ordinal()] = 28;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_REWARD.ordinal()] = 29;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_REWARD_BONUS.ordinal()] = 30;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_MEDITATION_REWARD.ordinal()] = 31;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_TASK_TAB_TASK_UNLOCKED.ordinal()] = 32;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_TASK_TAB_STAGE_COMPLETED.ordinal()] = 33;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_TASK_TAB_TASK_COMPLETED.ordinal()] = 34;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_TASK_TAB_REWARD.ordinal()] = 35;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_TASK_TAB_MEDITATION_REWARD.ordinal()] = 36;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_TASK_TAB_TASK_RESET.ordinal()] = 37;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_TASK_TAB_TASK_RARE_REWARD.ordinal()] = 38;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_QUEST_MESSAGE_ERROR.ordinal()] = 39;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_ACCEPTED_QUEST_OFFER.ordinal()] = 40;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_DID_NOT_ACCEPT_QUEST_OFFER.ordinal()] = 41;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_DID_NOT_RESPOND_TO_OFFER.ordinal()] = 42;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_YOU_DO_NOT_HAVE_ACTIVE_QUESTS.ordinal()] = 43;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_YOU_ARE_NOT_A_MEMBER_IN_A_PARTY.ordinal()] = 44;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_YOUR_PARTY_DOES_NOT_HAVE_ANY_MEMBERS.ordinal()] = 45;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_YOU_CAN_NOT_OFFER_QUEST_TO_SELF.ordinal()] = 46;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_IS_NOT_CREATED_YET.ordinal()] = 47;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_YOU_HAVE_ALREADY_A_PENDING_OFFER.ordinal()] = 48;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_INVALID_QUEST_NAME.ordinal()] = 49;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_ALREADY_A_PENDING_QUEST_OFFER_IN_PARTY.ordinal()] = 50;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_YOU_ARE_IN_PLAYER_IGNORED_LIST.ordinal()] = 51;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_IS_NOT_LOGGED_IN.ordinal()] = 52;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_IS_NOT_A_MEMBER_IN_THIS_PARTY.ordinal()] = 53;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_QUEST_IS_ALREADY_ACTIVE.ordinal()] = 54;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_QUEST_IS_ALREADY_SOLVED.ordinal()] = 55;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_HAS_MAX_ACTIVE_QUESTS.ordinal()] = 56;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_ALREADY_HAVE_A_HIGHSCORE_QUEST_ACTIVE.ordinal()] = 57;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_ALREADY_HAVE_A_TIME_LIMIT_QUEST_ACTIVE.ordinal()] = 58;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_HAS_NOT_SOLVED_ENOUGH_QUESTS.ordinal()] = 59;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_HAS_NOT_SOLVED_ENOUGH_FACTION_QUESTS.ordinal()] = 60;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_DOES_NOT_MEET_REQS.ordinal()] = 61;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_ALREAD_GETTING_A_QUEST.ordinal()] = 62;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_INVITATION.ordinal()] = 63;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_MERGE_INVITATION.ordinal()] = 64;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_DUEL_INVITATION.ordinal()] = 65;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_AI_TALK_SYSTEM.ordinal()] = 66;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_AI_ONSCREEN_LARGE.ordinal()] = 67;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_AI_ONSCREEN_SMALL.ordinal()] = 68;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_AI_TALK_BEGINNING.ordinal()] = 69;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_AI_TALK_COMBAT_WINNING.ordinal()] = 70;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_AI_TALK_COMBAT_LOOSING.ordinal()] = 71;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_AI_TALK_END.ordinal()] = 72;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_AI_TALK_FLEEING.ordinal()] = 73;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_AI_TALK_IDLE.ordinal()] = 74;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_AI_TALK_COMBAT_SURPRISE.ordinal()] = 75;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_AI_ENTERED_CHAMPION_SPAWN.ordinal()] = 76;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_AI_BEGIN_CHAMPION_STAGE.ordinal()] = 77;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkp.ksp[SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_IGNORED.ordinal()] = 78;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

