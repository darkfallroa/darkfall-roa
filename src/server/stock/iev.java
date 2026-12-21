// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFExternalObjectInfo$States;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$CompositeStateObjectTypes;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;

class iev {
    static final /* synthetic */ int[] oH;
    static final /* synthetic */ int[] iNp;
    static final /* synthetic */ int[] dFC;

    static {
        dFC = new int[SFStateObjectConstants$CompositeStateObjectTypes.values().length];
        try {
            iev.dFC[SFStateObjectConstants$CompositeStateObjectTypes.PARTY_MEMBER_INFO.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iev.dFC[SFStateObjectConstants$CompositeStateObjectTypes.CONQUEST_RABBIT_INFO.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        iNp = new int[SFExternalObjectInfo$States.values().length];
        try {
            iev.iNp[SFExternalObjectInfo$States.STATE_PENDING_ATTACHING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iev.iNp[SFExternalObjectInfo$States.STATE_PENDING_DETACHING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iev.iNp[SFExternalObjectInfo$States.STATE_ATTACHED.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iev.iNp[SFExternalObjectInfo$States.STATE_DETACHED.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        oH = new int[SFQuestDefinition$QuestTypes.values().length];
        try {
            iev.oH[SFQuestDefinition$QuestTypes.KILL_QUEST.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iev.oH[SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iev.oH[SFQuestDefinition$QuestTypes.GATHER_QUEST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iev.oH[SFQuestDefinition$QuestTypes.CREATE_OBJECT_QUEST.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

