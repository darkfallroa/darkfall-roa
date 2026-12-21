// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.abilities;

public final class SFComponentAbilitiesListPanel$SortColumn
extends Enum {
    public static final /* enum */ SFComponentAbilitiesListPanel$SortColumn NAME = new SFComponentAbilitiesListPanel$SortColumn("NAME", 0);
    public static final /* enum */ SFComponentAbilitiesListPanel$SortColumn LEVEL = new SFComponentAbilitiesListPanel$SortColumn("LEVEL", 1);
    public static final /* enum */ SFComponentAbilitiesListPanel$SortColumn EFFECT = new SFComponentAbilitiesListPanel$SortColumn("EFFECT", 2);
    public static final /* enum */ SFComponentAbilitiesListPanel$SortColumn REQUIREMENT = new SFComponentAbilitiesListPanel$SortColumn("REQUIREMENT", 3);
    private static final /* synthetic */ SFComponentAbilitiesListPanel$SortColumn[] cfgd;

    public static SFComponentAbilitiesListPanel$SortColumn[] values() {
        return (SFComponentAbilitiesListPanel$SortColumn[])cfgd.clone();
    }

    public static SFComponentAbilitiesListPanel$SortColumn valueOf(String string) {
        return Enum.valueOf(SFComponentAbilitiesListPanel$SortColumn.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponentAbilitiesListPanel$SortColumn() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFComponentAbilitiesListPanel$SortColumn[] uyu() {
        return new SFComponentAbilitiesListPanel$SortColumn[]{NAME, LEVEL, EFFECT, REQUIREMENT};
    }

    static {
        cfgd = SFComponentAbilitiesListPanel$SortColumn.uyu();
    }
}

