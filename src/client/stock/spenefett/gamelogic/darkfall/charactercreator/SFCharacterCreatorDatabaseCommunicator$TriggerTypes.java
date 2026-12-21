// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.darkfall.charactercreator;

public final class SFCharacterCreatorDatabaseCommunicator$TriggerTypes
extends Enum {
    public static final /* enum */ SFCharacterCreatorDatabaseCommunicator$TriggerTypes NEW_CHAR = new SFCharacterCreatorDatabaseCommunicator$TriggerTypes("NEW_CHAR", 0);
    public static final /* enum */ SFCharacterCreatorDatabaseCommunicator$TriggerTypes GET_PSO_ENABLED = new SFCharacterCreatorDatabaseCommunicator$TriggerTypes("GET_PSO_ENABLED", 1);
    public static final /* enum */ SFCharacterCreatorDatabaseCommunicator$TriggerTypes GET_CHAR_ENABLED_COUNT_FOR_ACCOUNT = new SFCharacterCreatorDatabaseCommunicator$TriggerTypes("GET_CHAR_ENABLED_COUNT_FOR_ACCOUNT", 2);
    private static final /* synthetic */ SFCharacterCreatorDatabaseCommunicator$TriggerTypes[] apg;

    public static SFCharacterCreatorDatabaseCommunicator$TriggerTypes[] values() {
        return (SFCharacterCreatorDatabaseCommunicator$TriggerTypes[])apg.clone();
    }

    public static SFCharacterCreatorDatabaseCommunicator$TriggerTypes valueOf(String string) {
        return Enum.valueOf(SFCharacterCreatorDatabaseCommunicator$TriggerTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFCharacterCreatorDatabaseCommunicator$TriggerTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFCharacterCreatorDatabaseCommunicator$TriggerTypes[] aer() {
        return new SFCharacterCreatorDatabaseCommunicator$TriggerTypes[]{NEW_CHAR, GET_PSO_ENABLED, GET_CHAR_ENABLED_COUNT_FOR_ACCOUNT};
    }

    static {
        apg = SFCharacterCreatorDatabaseCommunicator$TriggerTypes.aer();
    }
}

