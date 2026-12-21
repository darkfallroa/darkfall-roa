// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

final class SFGuiController$ModeEnum
extends Enum {
    public static final /* enum */ SFGuiController$ModeEnum NONE = new SFGuiController$ModeEnum("NONE", 0);
    public static final /* enum */ SFGuiController$ModeEnum GAME = new SFGuiController$ModeEnum("GAME", 1);
    public static final /* enum */ SFGuiController$ModeEnum CHCR = new SFGuiController$ModeEnum("CHCR", 2);
    private static final /* synthetic */ SFGuiController$ModeEnum[] anni;

    public static SFGuiController$ModeEnum[] values() {
        return (SFGuiController$ModeEnum[])anni.clone();
    }

    public static SFGuiController$ModeEnum valueOf(String string) {
        return Enum.valueOf(SFGuiController$ModeEnum.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFGuiController$ModeEnum() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFGuiController$ModeEnum[] mfy() {
        return new SFGuiController$ModeEnum[]{NONE, GAME, CHCR};
    }

    static {
        anni = SFGuiController$ModeEnum.mfy();
    }
}

