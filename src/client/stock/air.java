// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants$RespawnTypes;
import spenefett.gamelogic.framework.clientcontrol.SFExternalObjectInfo$States;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$CompositeStateObjectTypes;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;
import spenefett.gamelogic.framework.object.territory.SFContestFriendlyFire$Decision;
import spenefett.gamelogic.framework.object.trigger.SFTriggerVolumeAction$Types;
import spenefett.gamelogic.framework.object.trigger.SFTriggerVolumeCondition$Types;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;

class air {
    static final /* synthetic */ int[] dwd;
    static final /* synthetic */ int[] dwe;
    static final /* synthetic */ int[] chgo;
    static final /* synthetic */ int[] chgp;
    static final /* synthetic */ int[] dwf;
    static final /* synthetic */ int[] dwg;
    static final /* synthetic */ int[] dwh;
    static final /* synthetic */ int[] chgq;

    static {
        chgq = new int[SFContestFriendlyFire$Decision.values().length];
        try {
            air.chgq[SFContestFriendlyFire$Decision.TAG.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            air.chgq[SFContestFriendlyFire$Decision.RETAG.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            air.chgq[SFContestFriendlyFire$Decision.UNTAG.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        dwh = new int[SFStateObjectConstants$CompositeStateObjectTypes.values().length];
        try {
            air.dwh[SFStateObjectConstants$CompositeStateObjectTypes.PARTY_LINK_LEADER_INFO.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            air.dwh[SFStateObjectConstants$CompositeStateObjectTypes.PARTY_MEMBER_INFO.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            air.dwh[SFStateObjectConstants$CompositeStateObjectTypes.CONQUEST_RABBIT_INFO.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        dwg = new int[SFExternalObjectInfo$States.values().length];
        try {
            air.dwg[SFExternalObjectInfo$States.STATE_PENDING_ATTACHING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            air.dwg[SFExternalObjectInfo$States.STATE_PENDING_DETATCH_LOGOUT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            air.dwg[SFExternalObjectInfo$States.STATE_PENDING_DETACHING.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            air.dwg[SFExternalObjectInfo$States.STATE_ATTACHED.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            air.dwg[SFExternalObjectInfo$States.STATE_DETACHED.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        dwf = new int[SFDarkfallConstants$RespawnTypes.values().length];
        try {
            air.dwf[SFDarkfallConstants$RespawnTypes.House.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            air.dwf[SFDarkfallConstants$RespawnTypes.Nearest.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        chgp = new int[SFTriggerVolumeAction$Types.values().length];
        try {
            air.chgp[SFTriggerVolumeAction$Types.SPECIAL_EFFECT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            air.chgp[SFTriggerVolumeAction$Types.COMPLETE_QUEST_STEP.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            air.chgp[SFTriggerVolumeAction$Types.SPAWN_MONSTERS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            air.chgp[SFTriggerVolumeAction$Types.NOTIFY.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            air.chgp[SFTriggerVolumeAction$Types.BALLISTIC_LAUNCH.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            air.chgp[SFTriggerVolumeAction$Types.DISSIPATE_BEACON.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            air.chgp[SFTriggerVolumeAction$Types.MOVE_OBJECT.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        chgo = new int[SFTriggerVolumeCondition$Types.values().length];
        try {
            air.chgo[SFTriggerVolumeCondition$Types.HAS_ACTIVE_QUEST.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            air.chgo[SFTriggerVolumeCondition$Types.HAS_SOLVED_QUEST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            air.chgo[SFTriggerVolumeCondition$Types.LACKS_SOLVED_QUEST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            air.chgo[SFTriggerVolumeCondition$Types.HAS_ITEM.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        dwe = new int[SFQuestDefinition$QuestTypes.values().length];
        try {
            air.dwe[SFQuestDefinition$QuestTypes.KILL_QUEST.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            air.dwe[SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            air.dwe[SFQuestDefinition$QuestTypes.GATHER_QUEST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            air.dwe[SFQuestDefinition$QuestTypes.CREATE_OBJECT_QUEST.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        dwd = new int[SFConfirmationDialogConstants$ButtonTypes.values().length];
        try {
            air.dwd[SFConfirmationDialogConstants$ButtonTypes.Accept.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            air.dwd[SFConfirmationDialogConstants$ButtonTypes.Decline.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

