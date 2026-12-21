// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorDatabaseCommunicator$TriggerTypes;

class dhj {
    static final /* synthetic */ int[] ern;

    static {
        ern = new int[SFCharacterCreatorDatabaseCommunicator$TriggerTypes.values().length];
        try {
            dhj.ern[SFCharacterCreatorDatabaseCommunicator$TriggerTypes.NEW_CHAR.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dhj.ern[SFCharacterCreatorDatabaseCommunicator$TriggerTypes.GET_PSO_ENABLED.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dhj.ern[SFCharacterCreatorDatabaseCommunicator$TriggerTypes.GET_CHAR_ENABLED_COUNT_FOR_ACCOUNT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

