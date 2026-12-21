// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.darkfall.charactercreator;

final class SFCharacterCreatorManager$NameCheckStates
extends Enum {
    public static final /* enum */ SFCharacterCreatorManager$NameCheckStates TO_GO_NEXT_SCREEN = new SFCharacterCreatorManager$NameCheckStates("TO_GO_NEXT_SCREEN", 0);
    public static final /* enum */ SFCharacterCreatorManager$NameCheckStates CHECK_NAME_ONLY = new SFCharacterCreatorManager$NameCheckStates("CHECK_NAME_ONLY", 1);
    private static final /* synthetic */ SFCharacterCreatorManager$NameCheckStates[] aqq;

    public static SFCharacterCreatorManager$NameCheckStates[] values() {
        return (SFCharacterCreatorManager$NameCheckStates[])aqq.clone();
    }

    public static SFCharacterCreatorManager$NameCheckStates valueOf(String string) {
        return Enum.valueOf(SFCharacterCreatorManager$NameCheckStates.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFCharacterCreatorManager$NameCheckStates() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFCharacterCreatorManager$NameCheckStates[] afe() {
        return new SFCharacterCreatorManager$NameCheckStates[]{TO_GO_NEXT_SCREEN, CHECK_NAME_ONLY};
    }

    static {
        aqq = SFCharacterCreatorManager$NameCheckStates.afe();
    }
}

