// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.abilities;

public final class SFAbilityEntry$Kind
extends Enum {
    public static final /* enum */ SFAbilityEntry$Kind CATEGORY = new SFAbilityEntry$Kind("CATEGORY", 0);
    public static final /* enum */ SFAbilityEntry$Kind SCHOOL = new SFAbilityEntry$Kind("SCHOOL", 1);
    public static final /* enum */ SFAbilityEntry$Kind WEAPON_CATEGORY = new SFAbilityEntry$Kind("WEAPON_CATEGORY", 2);
    public static final /* enum */ SFAbilityEntry$Kind SUBCATEGORY = new SFAbilityEntry$Kind("SUBCATEGORY", 3);
    public static final /* enum */ SFAbilityEntry$Kind CRAFTING_SKILL = new SFAbilityEntry$Kind("CRAFTING_SKILL", 4);
    public static final /* enum */ SFAbilityEntry$Kind ABILITY = new SFAbilityEntry$Kind("ABILITY", 5);
    private static final /* synthetic */ SFAbilityEntry$Kind[] cfao;

    public static SFAbilityEntry$Kind[] values() {
        return (SFAbilityEntry$Kind[])cfao.clone();
    }

    public static SFAbilityEntry$Kind valueOf(String string) {
        return Enum.valueOf(SFAbilityEntry$Kind.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAbilityEntry$Kind() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAbilityEntry$Kind[] uxx() {
        return new SFAbilityEntry$Kind[]{CATEGORY, SCHOOL, WEAPON_CATEGORY, SUBCATEGORY, CRAFTING_SKILL, ABILITY};
    }

    static {
        cfao = SFAbilityEntry$Kind.uxx();
    }
}

