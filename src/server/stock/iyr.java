// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentType;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$SlotType;

class iyr {
    static final /* synthetic */ int[] eKc;
    static final /* synthetic */ int[] eKd;
    static final /* synthetic */ int[] cuZ;

    static {
        cuZ = new int[SFEnchantmentConstants$EnchantmentSlotTypes.values().length];
        try {
            iyr.cuZ[SFEnchantmentConstants$EnchantmentSlotTypes.ITEM.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        eKd = new int[SFEnchantmentConstants$SlotType.values().length];
        try {
            iyr.eKd[SFEnchantmentConstants$SlotType.INGREDIENT_1.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iyr.eKd[SFEnchantmentConstants$SlotType.INGREDIENT_2.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iyr.eKd[SFEnchantmentConstants$SlotType.INGREDIENT_3.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iyr.eKd[SFEnchantmentConstants$SlotType.RARE_INGREDIENT.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        eKc = new int[SFEnchantmentConstants$EnchantmentType.values().length];
        try {
            iyr.eKc[SFEnchantmentConstants$EnchantmentType.PREFIX.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iyr.eKc[SFEnchantmentConstants$EnchantmentType.POSTFIX.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iyr.eKc[SFEnchantmentConstants$EnchantmentType.TRANSMUTATION.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

