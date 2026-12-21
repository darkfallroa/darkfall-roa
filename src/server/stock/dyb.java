// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentType;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$SlotType;

class dyb {
    static final /* synthetic */ int[] eKc;
    static final /* synthetic */ int[] eKd;
    static final /* synthetic */ int[] cuZ;

    static {
        cuZ = new int[SFEnchantmentConstants$EnchantmentSlotTypes.values().length];
        try {
            dyb.cuZ[SFEnchantmentConstants$EnchantmentSlotTypes.ITEM.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dyb.cuZ[SFEnchantmentConstants$EnchantmentSlotTypes.POSTFIX_RARE_INGREDIENT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dyb.cuZ[SFEnchantmentConstants$EnchantmentSlotTypes.PREFIX_RARE_INGREDIENT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dyb.cuZ[SFEnchantmentConstants$EnchantmentSlotTypes.TRANSMUTATION_RARE_INGREDIENT.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        eKd = new int[SFEnchantmentConstants$SlotType.values().length];
        try {
            dyb.eKd[SFEnchantmentConstants$SlotType.INGREDIENT_1.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dyb.eKd[SFEnchantmentConstants$SlotType.INGREDIENT_2.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dyb.eKd[SFEnchantmentConstants$SlotType.INGREDIENT_3.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dyb.eKd[SFEnchantmentConstants$SlotType.RARE_INGREDIENT.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        eKc = new int[SFEnchantmentConstants$EnchantmentType.values().length];
        try {
            dyb.eKc[SFEnchantmentConstants$EnchantmentType.PREFIX.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dyb.eKc[SFEnchantmentConstants$EnchantmentType.POSTFIX.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dyb.eKc[SFEnchantmentConstants$EnchantmentType.TRANSMUTATION.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

