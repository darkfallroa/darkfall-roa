// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.abilities;

public final class SFComponentAbilitiesListPanel$ListMode
extends Enum {
    public static final /* enum */ SFComponentAbilitiesListPanel$ListMode ABILITIES = new SFComponentAbilitiesListPanel$ListMode("ABILITIES", 0);
    public static final /* enum */ SFComponentAbilitiesListPanel$ListMode RECIPES = new SFComponentAbilitiesListPanel$ListMode("RECIPES", 1);
    public static final /* enum */ SFComponentAbilitiesListPanel$ListMode MIXED = new SFComponentAbilitiesListPanel$ListMode("MIXED", 2);
    private static final /* synthetic */ SFComponentAbilitiesListPanel$ListMode[] cfgc;

    public static SFComponentAbilitiesListPanel$ListMode[] values() {
        return (SFComponentAbilitiesListPanel$ListMode[])cfgc.clone();
    }

    public static SFComponentAbilitiesListPanel$ListMode valueOf(String string) {
        return Enum.valueOf(SFComponentAbilitiesListPanel$ListMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponentAbilitiesListPanel$ListMode() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFComponentAbilitiesListPanel$ListMode[] uyt() {
        return new SFComponentAbilitiesListPanel$ListMode[]{ABILITIES, RECIPES, MIXED};
    }

    static {
        cfgc = SFComponentAbilitiesListPanel$ListMode.uyt();
    }
}

