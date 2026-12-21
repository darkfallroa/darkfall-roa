// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentType;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$SlotType;

public class inp {
    public static final /* synthetic */ int[] aret;
    public static final /* synthetic */ int[] areu;
    public static final /* synthetic */ int[] arev;

    static {
        arev = new int[SFEnchantmentConstants$EnchantmentSlotTypes.values().length];
        try {
            inp.arev[SFEnchantmentConstants$EnchantmentSlotTypes.ITEM.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            inp.arev[SFEnchantmentConstants$EnchantmentSlotTypes.POSTFIX_RARE_INGREDIENT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            inp.arev[SFEnchantmentConstants$EnchantmentSlotTypes.PREFIX_RARE_INGREDIENT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            inp.arev[SFEnchantmentConstants$EnchantmentSlotTypes.TRANSMUTATION_RARE_INGREDIENT.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        areu = new int[SFEnchantmentConstants$SlotType.values().length];
        try {
            inp.areu[SFEnchantmentConstants$SlotType.INGREDIENT_1.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            inp.areu[SFEnchantmentConstants$SlotType.INGREDIENT_2.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            inp.areu[SFEnchantmentConstants$SlotType.INGREDIENT_3.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            inp.areu[SFEnchantmentConstants$SlotType.RARE_INGREDIENT.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        aret = new int[SFEnchantmentConstants$EnchantmentType.values().length];
        try {
            inp.aret[SFEnchantmentConstants$EnchantmentType.PREFIX.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            inp.aret[SFEnchantmentConstants$EnchantmentType.POSTFIX.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            inp.aret[SFEnchantmentConstants$EnchantmentType.TRANSMUTATION.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

