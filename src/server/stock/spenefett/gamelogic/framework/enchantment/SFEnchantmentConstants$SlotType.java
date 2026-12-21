// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.enchantment;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public enum SFEnchantmentConstants$SlotType {
    INGREDIENT_1,
    INGREDIENT_2,
    INGREDIENT_3,
    RARE_INGREDIENT;

    public static final List ListOfValue;

    static {
        ListOfValue = Collections.unmodifiableList(Arrays.asList(SFEnchantmentConstants$SlotType.class.getEnumConstants()));
    }
}

