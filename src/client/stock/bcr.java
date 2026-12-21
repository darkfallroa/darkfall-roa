// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.internalmessage.SFAIInternalMessage$SFAIInternalMessageTypes;
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonsterHold$Tick;
import spenefett.gamelogic.framework.object.ai.monster.manager.SFAIChatManager$SFAIChatParameters;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants$SFAIMonsterAttackSpeed;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants$SFAIMonsterFOV;
import spenefett.gamelogic.framework.object.ai.util.timer.SFAITimer$SFAITimerType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$MagicSkillCategoryTypes;

public class bcr {
    public static final /* synthetic */ int[] iim;
    public static final /* synthetic */ int[] iin;
    public static final /* synthetic */ int[] iio;
    public static final /* synthetic */ int[] iip;
    public static final /* synthetic */ int[] iiq;
    public static final /* synthetic */ int[] iir;
    public static final /* synthetic */ int[] cmhx;
    public static final /* synthetic */ int[] iis;

    static {
        iis = new int[SFAITimer$SFAITimerType.values().length];
        try {
            bcr.iis[SFAITimer$SFAITimerType.MONSTER_INITIALISATION_TAKE1.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.iis[SFAITimer$SFAITimerType.MONSTER_INITIALISATION_TAKE2.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.iis[SFAITimer$SFAITimerType.MONSTER_INITIALISATION_TAKE3.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.iis[SFAITimer$SFAITimerType.ATTACK.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.iis[SFAITimer$SFAITimerType.CHAT.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.iis[SFAITimer$SFAITimerType.SUICIDE.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.iis[SFAITimer$SFAITimerType.DROWNING.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.iis[SFAITimer$SFAITimerType.NO_SOURCE.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        cmhx = new int[SFAIMonsterHold$Tick.values().length];
        try {
            bcr.cmhx[SFAIMonsterHold$Tick.HOLD_STUN.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.cmhx[SFAIMonsterHold$Tick.STUN_ENDED.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.cmhx[SFAIMonsterHold$Tick.GUARD_RAISED.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.cmhx[SFAIMonsterHold$Tick.HOLD_GUARD.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.cmhx[SFAIMonsterHold$Tick.GUARD_LOWERED.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.cmhx[SFAIMonsterHold$Tick.FREE.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        iir = new int[SFChatConstants$ChatNotificationType.values().length];
        try {
            bcr.iir[SFChatConstants$ChatNotificationType.NOTIFICATION_AI_TALK_COMBAT_SURPRISE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.iir[SFChatConstants$ChatNotificationType.NOTIFICATION_AI_TALK_IDLE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.iir[SFChatConstants$ChatNotificationType.NOTIFICATION_AI_TALK_BEGINNING.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.iir[SFChatConstants$ChatNotificationType.NOTIFICATION_AI_TALK_COMBAT_LOOSING.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.iir[SFChatConstants$ChatNotificationType.NOTIFICATION_AI_TALK_COMBAT_WINNING.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.iir[SFChatConstants$ChatNotificationType.NOTIFICATION_AI_TALK_END.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.iir[SFChatConstants$ChatNotificationType.NOTIFICATION_AI_TALK_FLEEING.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        iiq = new int[SFAIChatManager$SFAIChatParameters.values().length];
        try {
            bcr.iiq[SFAIChatManager$SFAIChatParameters.MONSTER_NAME.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.iiq[SFAIChatManager$SFAIChatParameters.PLAYER_FIRST_NAME.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.iiq[SFAIChatManager$SFAIChatParameters.PLAYER_LAST_NAME.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.iiq[SFAIChatManager$SFAIChatParameters.PLAYER_GENDER.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.iiq[SFAIChatManager$SFAIChatParameters.PLAYER_RACE.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        iip = new int[SFAIInternalMessage$SFAIInternalMessageTypes.values().length];
        try {
            bcr.iip[SFAIInternalMessage$SFAIInternalMessageTypes.EVENT_OCCURED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.iip[SFAIInternalMessage$SFAIInternalMessageTypes.POINT_INSIDE_NAVMESH.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.iip[SFAIInternalMessage$SFAIInternalMessageTypes.POINT_OUTSIDE_NAVMESH.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.iip[SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_SOURCE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.iip[SFAIInternalMessage$SFAIInternalMessageTypes.PATH_READY.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.iip[SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_NAVMESH.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.iip[SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_DESTINATION.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.iip[SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_CONNECTION.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        iio = new int[SFAIConstants$SFAIMonsterFOV.values().length];
        try {
            bcr.iio[SFAIConstants$SFAIMonsterFOV.FOV0.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.iio[SFAIConstants$SFAIMonsterFOV.FOV180.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.iio[SFAIConstants$SFAIMonsterFOV.FOV270.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.iio[SFAIConstants$SFAIMonsterFOV.FOV360.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.iio[SFAIConstants$SFAIMonsterFOV.FOV90.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        iin = new int[SFAIConstants$SFAIMonsterAttackSpeed.values().length];
        try {
            bcr.iin[SFAIConstants$SFAIMonsterAttackSpeed.VERY_SLOW.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.iin[SFAIConstants$SFAIMonsterAttackSpeed.SLOW.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.iin[SFAIConstants$SFAIMonsterAttackSpeed.NORMAL.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.iin[SFAIConstants$SFAIMonsterAttackSpeed.FAST.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.iin[SFAIConstants$SFAIMonsterAttackSpeed.VERY_FAST.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        iim = new int[SFSkillConstants$MagicSkillCategoryTypes.values().length];
        try {
            bcr.iim[SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_AREA_OF_EFFECT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.iim[SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_FRONT_MULTIHIT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcr.iim[SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_FRONT_SINGLEHIT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

