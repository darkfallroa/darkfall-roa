// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.internalmessage.SFAIInternalMessage$SFAIInternalMessageTypes;
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster$SFAIAOEDamageSourcePosition;
import spenefett.gamelogic.framework.object.ai.monster.manager.SFAIChatManager$SFAIChatParameters;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants$SFAIMonsterAttackSpeed;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants$SFAIMonsterFOV;
import spenefett.gamelogic.framework.object.ai.util.timer.SFAITimer$SFAITimerType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$MagicSkillCategoryTypes;

class hpc {
    static final /* synthetic */ int[] eAa;
    static final /* synthetic */ int[] itT;
    static final /* synthetic */ int[] itU;
    static final /* synthetic */ int[] eCy;
    static final /* synthetic */ int[] fEM;
    static final /* synthetic */ int[] hBM;
    static final /* synthetic */ int[] hoA;
    static final /* synthetic */ int[] cIG;

    static {
        cIG = new int[SFAITimer$SFAITimerType.values().length];
        try {
            hpc.cIG[SFAITimer$SFAITimerType.MONSTER_INITIALISATION_TAKE1.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.cIG[SFAITimer$SFAITimerType.MONSTER_INITIALISATION_TAKE2.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.cIG[SFAITimer$SFAITimerType.MONSTER_INITIALISATION_TAKE3.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.cIG[SFAITimer$SFAITimerType.ATTACK.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.cIG[SFAITimer$SFAITimerType.CHAT.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.cIG[SFAITimer$SFAITimerType.SUICIDE.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.cIG[SFAITimer$SFAITimerType.DROWNING.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.cIG[SFAITimer$SFAITimerType.NO_SOURCE.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        hoA = new int[SFChatConstants$ChatNotificationType.values().length];
        try {
            hpc.hoA[SFChatConstants$ChatNotificationType.NOTIFICATION_AI_TALK_COMBAT_SURPRISE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.hoA[SFChatConstants$ChatNotificationType.NOTIFICATION_AI_TALK_IDLE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.hoA[SFChatConstants$ChatNotificationType.NOTIFICATION_AI_TALK_BEGINNING.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.hoA[SFChatConstants$ChatNotificationType.NOTIFICATION_AI_TALK_COMBAT_LOOSING.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.hoA[SFChatConstants$ChatNotificationType.NOTIFICATION_AI_TALK_COMBAT_WINNING.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.hoA[SFChatConstants$ChatNotificationType.NOTIFICATION_AI_TALK_END.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.hoA[SFChatConstants$ChatNotificationType.NOTIFICATION_AI_TALK_FLEEING.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        hBM = new int[SFAIChatManager$SFAIChatParameters.values().length];
        try {
            hpc.hBM[SFAIChatManager$SFAIChatParameters.MONSTER_NAME.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.hBM[SFAIChatManager$SFAIChatParameters.PLAYER_FIRST_NAME.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.hBM[SFAIChatManager$SFAIChatParameters.PLAYER_LAST_NAME.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.hBM[SFAIChatManager$SFAIChatParameters.PLAYER_GENDER.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.hBM[SFAIChatManager$SFAIChatParameters.PLAYER_RACE.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        fEM = new int[SFAIInternalMessage$SFAIInternalMessageTypes.values().length];
        try {
            hpc.fEM[SFAIInternalMessage$SFAIInternalMessageTypes.EVENT_OCCURED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.fEM[SFAIInternalMessage$SFAIInternalMessageTypes.POINT_INSIDE_NAVMESH.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.fEM[SFAIInternalMessage$SFAIInternalMessageTypes.POINT_OUTSIDE_NAVMESH.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.fEM[SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_SOURCE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.fEM[SFAIInternalMessage$SFAIInternalMessageTypes.PATH_READY.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.fEM[SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_NAVMESH.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.fEM[SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_DESTINATION.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.fEM[SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_CONNECTION.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        eCy = new int[SFAIConstants$SFAIMonsterFOV.values().length];
        try {
            hpc.eCy[SFAIConstants$SFAIMonsterFOV.FOV0.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.eCy[SFAIConstants$SFAIMonsterFOV.FOV180.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.eCy[SFAIConstants$SFAIMonsterFOV.FOV270.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.eCy[SFAIConstants$SFAIMonsterFOV.FOV360.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.eCy[SFAIConstants$SFAIMonsterFOV.FOV90.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        itU = new int[SFAIConstants$SFAIMonsterAttackSpeed.values().length];
        try {
            hpc.itU[SFAIConstants$SFAIMonsterAttackSpeed.VERY_SLOW.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.itU[SFAIConstants$SFAIMonsterAttackSpeed.SLOW.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.itU[SFAIConstants$SFAIMonsterAttackSpeed.NORMAL.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.itU[SFAIConstants$SFAIMonsterAttackSpeed.FAST.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.itU[SFAIConstants$SFAIMonsterAttackSpeed.VERY_FAST.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        itT = new int[SFAIMonster$SFAIAOEDamageSourcePosition.values().length];
        try {
            hpc.itT[SFAIMonster$SFAIAOEDamageSourcePosition.BACK.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.itT[SFAIMonster$SFAIAOEDamageSourcePosition.FRONT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.itT[SFAIMonster$SFAIAOEDamageSourcePosition.RANDOM.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.itT[SFAIMonster$SFAIAOEDamageSourcePosition.ONPLACE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        eAa = new int[SFSkillConstants$MagicSkillCategoryTypes.values().length];
        try {
            hpc.eAa[SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_AREA_OF_EFFECT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.eAa[SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_FRONT_MULTIHIT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hpc.eAa[SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_FRONT_SINGLEHIT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

