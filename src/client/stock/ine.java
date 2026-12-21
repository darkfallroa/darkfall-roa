// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentType;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$SlotType;

class ine {
    static final /* synthetic */ int[] arbi;
    static final /* synthetic */ int[] arbj;
    static final /* synthetic */ int[] arbk;

    static {
        arbk = new int[SFEnchantmentConstants$EnchantmentSlotTypes.values().length];
        try {
            ine.arbk[SFEnchantmentConstants$EnchantmentSlotTypes.ITEM.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        arbj = new int[SFEnchantmentConstants$SlotType.values().length];
        try {
            ine.arbj[SFEnchantmentConstants$SlotType.INGREDIENT_1.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ine.arbj[SFEnchantmentConstants$SlotType.INGREDIENT_2.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ine.arbj[SFEnchantmentConstants$SlotType.INGREDIENT_3.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ine.arbj[SFEnchantmentConstants$SlotType.RARE_INGREDIENT.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        arbi = new int[SFEnchantmentConstants$EnchantmentType.values().length];
        try {
            ine.arbi[SFEnchantmentConstants$EnchantmentType.PREFIX.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ine.arbi[SFEnchantmentConstants$EnchantmentType.POSTFIX.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ine.arbi[SFEnchantmentConstants$EnchantmentType.TRANSMUTATION.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

