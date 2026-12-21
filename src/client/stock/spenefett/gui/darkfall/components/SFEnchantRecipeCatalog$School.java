// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.components;

public final class SFEnchantRecipeCatalog$School
extends Enum {
    public static final /* enum */ SFEnchantRecipeCatalog$School FIRE = new SFEnchantRecipeCatalog$School("FIRE", 0);
    public static final /* enum */ SFEnchantRecipeCatalog$School WATER = new SFEnchantRecipeCatalog$School("WATER", 1);
    public static final /* enum */ SFEnchantRecipeCatalog$School AIR = new SFEnchantRecipeCatalog$School("AIR", 2);
    public static final /* enum */ SFEnchantRecipeCatalog$School EARTH = new SFEnchantRecipeCatalog$School("EARTH", 3);
    public static final /* enum */ SFEnchantRecipeCatalog$School ARCANE = new SFEnchantRecipeCatalog$School("ARCANE", 4);
    public static final /* enum */ SFEnchantRecipeCatalog$School NECROMANCY = new SFEnchantRecipeCatalog$School("NECROMANCY", 5);
    public static final /* enum */ SFEnchantRecipeCatalog$School SPELLCHANTING = new SFEnchantRecipeCatalog$School("SPELLCHANTING", 6);
    public static final /* enum */ SFEnchantRecipeCatalog$School WITCHCRAFT = new SFEnchantRecipeCatalog$School("WITCHCRAFT", 7);
    private static final /* synthetic */ SFEnchantRecipeCatalog$School[] atel;

    public static SFEnchantRecipeCatalog$School[] values() {
        return (SFEnchantRecipeCatalog$School[])atel.clone();
    }

    public static SFEnchantRecipeCatalog$School valueOf(String string) {
        return Enum.valueOf(SFEnchantRecipeCatalog$School.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFEnchantRecipeCatalog$School() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFEnchantRecipeCatalog$School[] nsj() {
        return new SFEnchantRecipeCatalog$School[]{FIRE, WATER, AIR, EARTH, ARCANE, NECROMANCY, SPELLCHANTING, WITCHCRAFT};
    }

    static {
        atel = SFEnchantRecipeCatalog$School.nsj();
    }
}

