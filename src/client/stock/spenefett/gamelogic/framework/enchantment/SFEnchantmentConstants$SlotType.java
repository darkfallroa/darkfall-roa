// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.enchantment;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class SFEnchantmentConstants$SlotType
extends Enum {
    public static final /* enum */ SFEnchantmentConstants$SlotType INGREDIENT_1 = new SFEnchantmentConstants$SlotType("INGREDIENT_1", 0);
    public static final /* enum */ SFEnchantmentConstants$SlotType INGREDIENT_2 = new SFEnchantmentConstants$SlotType("INGREDIENT_2", 1);
    public static final /* enum */ SFEnchantmentConstants$SlotType INGREDIENT_3 = new SFEnchantmentConstants$SlotType("INGREDIENT_3", 2);
    public static final /* enum */ SFEnchantmentConstants$SlotType RARE_INGREDIENT = new SFEnchantmentConstants$SlotType("RARE_INGREDIENT", 3);
    public static final List ListOfValue;
    private static final /* synthetic */ SFEnchantmentConstants$SlotType[] hgv;

    public static SFEnchantmentConstants$SlotType[] values() {
        return (SFEnchantmentConstants$SlotType[])hgv.clone();
    }

    public static SFEnchantmentConstants$SlotType valueOf(String string) {
        return Enum.valueOf(SFEnchantmentConstants$SlotType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFEnchantmentConstants$SlotType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFEnchantmentConstants$SlotType[] chl() {
        return new SFEnchantmentConstants$SlotType[]{INGREDIENT_1, INGREDIENT_2, INGREDIENT_3, RARE_INGREDIENT};
    }

    static {
        hgv = SFEnchantmentConstants$SlotType.chl();
        ListOfValue = Collections.unmodifiableList(Arrays.asList((SFEnchantmentConstants$SlotType[])SFEnchantmentConstants$SlotType.class.getEnumConstants()));
    }
}

