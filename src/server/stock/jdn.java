// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;

class jdn {
    static final /* synthetic */ int[] cuZ;

    static {
        cuZ = new int[SFEnchantmentConstants$EnchantmentSlotTypes.values().length];
        try {
            jdn.cuZ[SFEnchantmentConstants$EnchantmentSlotTypes.PREFIX_RARE_INGREDIENT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jdn.cuZ[SFEnchantmentConstants$EnchantmentSlotTypes.POSTFIX_RARE_INGREDIENT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

