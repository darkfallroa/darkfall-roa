// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.enchantment;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentType;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$SlotType;

public final class SFEnchantmentConstants$EnchantmentSlotTypes
extends Enum {
    public static final /* enum */ SFEnchantmentConstants$EnchantmentSlotTypes ITEM;
    public static final /* enum */ SFEnchantmentConstants$EnchantmentSlotTypes TRANSMUTATION_RARE_INGREDIENT;
    public static final /* enum */ SFEnchantmentConstants$EnchantmentSlotTypes TRANSMUTATION_INGREDIENT_1;
    public static final /* enum */ SFEnchantmentConstants$EnchantmentSlotTypes TRANSMUTATION_INGREDIENT_2;
    public static final /* enum */ SFEnchantmentConstants$EnchantmentSlotTypes TRANSMUTATION_INGREDIENT_3;
    public static final /* enum */ SFEnchantmentConstants$EnchantmentSlotTypes PREFIX_RARE_INGREDIENT;
    public static final /* enum */ SFEnchantmentConstants$EnchantmentSlotTypes PREFIX_INGREDIENT_1;
    public static final /* enum */ SFEnchantmentConstants$EnchantmentSlotTypes PREFIX_INGREDIENT_2;
    public static final /* enum */ SFEnchantmentConstants$EnchantmentSlotTypes PREFIX_INGREDIENT_3;
    public static final /* enum */ SFEnchantmentConstants$EnchantmentSlotTypes POSTFIX_RARE_INGREDIENT;
    public static final /* enum */ SFEnchantmentConstants$EnchantmentSlotTypes POSTFIX_INGREDIENT_1;
    public static final /* enum */ SFEnchantmentConstants$EnchantmentSlotTypes POSTFIX_INGREDIENT_2;
    public static final /* enum */ SFEnchantmentConstants$EnchantmentSlotTypes POSTFIX_INGREDIENT_3;
    public final SFEnchantmentConstants$EnchantmentType EnchantmentType;
    public final SFEnchantmentConstants$SlotType SlotType;
    public static final List ListOfValue;
    private static final /* synthetic */ SFEnchantmentConstants$EnchantmentSlotTypes[] hgs;
    static final /* synthetic */ boolean hgt;

    public static SFEnchantmentConstants$EnchantmentSlotTypes[] values() {
        return (SFEnchantmentConstants$EnchantmentSlotTypes[])hgs.clone();
    }

    public static SFEnchantmentConstants$EnchantmentSlotTypes valueOf(String string) {
        return Enum.valueOf(SFEnchantmentConstants$EnchantmentSlotTypes.class, string);
    }

    /*
     * WARNING - void declaration
     */
    private SFEnchantmentConstants$EnchantmentSlotTypes() {
        void var4_2;
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.EnchantmentType = var3_1;
        this.SlotType = var4_2;
    }

    public static SFEnchantmentConstants$EnchantmentSlotTypes getValueByEnchantmentTypeAndSlotType(SFEnchantmentConstants$EnchantmentType sFEnchantmentConstants$EnchantmentType, SFEnchantmentConstants$SlotType sFEnchantmentConstants$SlotType) {
        SFEnchantmentConstants$EnchantmentSlotTypes[] sFEnchantmentConstants$EnchantmentSlotTypesArray = (SFEnchantmentConstants$EnchantmentSlotTypes[])SFEnchantmentConstants$EnchantmentSlotTypes.class.getEnumConstants();
        int n = sFEnchantmentConstants$EnchantmentSlotTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (sFEnchantmentConstants$EnchantmentSlotTypesArray[i].EnchantmentType != sFEnchantmentConstants$EnchantmentType || sFEnchantmentConstants$EnchantmentSlotTypesArray[i].SlotType != sFEnchantmentConstants$SlotType) continue;
            return sFEnchantmentConstants$EnchantmentSlotTypesArray[i];
        }
        if (!hgt) {
            throw new AssertionError((Object)("EnchantmentType=" + String.valueOf((Object)sFEnchantmentConstants$EnchantmentType) + ", SlotType=" + String.valueOf((Object)sFEnchantmentConstants$SlotType)));
        }
        return null;
    }

    public static SFEnchantmentConstants$EnchantmentSlotTypes getEnchantmentSlotType(int n) {
        SFEnchantmentConstants$EnchantmentSlotTypes[] sFEnchantmentConstants$EnchantmentSlotTypesArray = (SFEnchantmentConstants$EnchantmentSlotTypes[])SFEnchantmentConstants$EnchantmentSlotTypes.class.getEnumConstants();
        if (n < 0 || n >= sFEnchantmentConstants$EnchantmentSlotTypesArray.length) {
            nhv.aav(5, "EnchantmentSlotTypes", "getEnchantmentSlotType() Ordinal is invalid.");
            return null;
        }
        return sFEnchantmentConstants$EnchantmentSlotTypesArray[n];
    }

    public static final boolean isRareIngredient(SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes) {
        switch (sFEnchantmentConstants$EnchantmentSlotTypes.ordinal()) {
            case 1: 
            case 5: 
            case 9: {
                return true;
            }
        }
        return false;
    }

    private static /* synthetic */ SFEnchantmentConstants$EnchantmentSlotTypes[] chj() {
        return new SFEnchantmentConstants$EnchantmentSlotTypes[]{ITEM, TRANSMUTATION_RARE_INGREDIENT, TRANSMUTATION_INGREDIENT_1, TRANSMUTATION_INGREDIENT_2, TRANSMUTATION_INGREDIENT_3, PREFIX_RARE_INGREDIENT, PREFIX_INGREDIENT_1, PREFIX_INGREDIENT_2, PREFIX_INGREDIENT_3, POSTFIX_RARE_INGREDIENT, POSTFIX_INGREDIENT_1, POSTFIX_INGREDIENT_2, POSTFIX_INGREDIENT_3};
    }

    static {
        hgt = !SFEnchantmentConstants.class.desiredAssertionStatus();
        ITEM = new SFEnchantmentConstants$EnchantmentSlotTypes("ITEM", 0, null, null);
        TRANSMUTATION_RARE_INGREDIENT = new SFEnchantmentConstants$EnchantmentSlotTypes("TRANSMUTATION_RARE_INGREDIENT", 1, SFEnchantmentConstants$EnchantmentType.TRANSMUTATION, SFEnchantmentConstants$SlotType.RARE_INGREDIENT);
        TRANSMUTATION_INGREDIENT_1 = new SFEnchantmentConstants$EnchantmentSlotTypes("TRANSMUTATION_INGREDIENT_1", 2, SFEnchantmentConstants$EnchantmentType.TRANSMUTATION, SFEnchantmentConstants$SlotType.INGREDIENT_1);
        TRANSMUTATION_INGREDIENT_2 = new SFEnchantmentConstants$EnchantmentSlotTypes("TRANSMUTATION_INGREDIENT_2", 3, SFEnchantmentConstants$EnchantmentType.TRANSMUTATION, SFEnchantmentConstants$SlotType.INGREDIENT_2);
        TRANSMUTATION_INGREDIENT_3 = new SFEnchantmentConstants$EnchantmentSlotTypes("TRANSMUTATION_INGREDIENT_3", 4, SFEnchantmentConstants$EnchantmentType.TRANSMUTATION, SFEnchantmentConstants$SlotType.INGREDIENT_3);
        PREFIX_RARE_INGREDIENT = new SFEnchantmentConstants$EnchantmentSlotTypes("PREFIX_RARE_INGREDIENT", 5, SFEnchantmentConstants$EnchantmentType.PREFIX, SFEnchantmentConstants$SlotType.RARE_INGREDIENT);
        PREFIX_INGREDIENT_1 = new SFEnchantmentConstants$EnchantmentSlotTypes("PREFIX_INGREDIENT_1", 6, SFEnchantmentConstants$EnchantmentType.PREFIX, SFEnchantmentConstants$SlotType.INGREDIENT_1);
        PREFIX_INGREDIENT_2 = new SFEnchantmentConstants$EnchantmentSlotTypes("PREFIX_INGREDIENT_2", 7, SFEnchantmentConstants$EnchantmentType.PREFIX, SFEnchantmentConstants$SlotType.INGREDIENT_2);
        PREFIX_INGREDIENT_3 = new SFEnchantmentConstants$EnchantmentSlotTypes("PREFIX_INGREDIENT_3", 8, SFEnchantmentConstants$EnchantmentType.PREFIX, SFEnchantmentConstants$SlotType.INGREDIENT_3);
        POSTFIX_RARE_INGREDIENT = new SFEnchantmentConstants$EnchantmentSlotTypes("POSTFIX_RARE_INGREDIENT", 9, SFEnchantmentConstants$EnchantmentType.POSTFIX, SFEnchantmentConstants$SlotType.RARE_INGREDIENT);
        POSTFIX_INGREDIENT_1 = new SFEnchantmentConstants$EnchantmentSlotTypes("POSTFIX_INGREDIENT_1", 10, SFEnchantmentConstants$EnchantmentType.POSTFIX, SFEnchantmentConstants$SlotType.INGREDIENT_1);
        POSTFIX_INGREDIENT_2 = new SFEnchantmentConstants$EnchantmentSlotTypes("POSTFIX_INGREDIENT_2", 11, SFEnchantmentConstants$EnchantmentType.POSTFIX, SFEnchantmentConstants$SlotType.INGREDIENT_2);
        POSTFIX_INGREDIENT_3 = new SFEnchantmentConstants$EnchantmentSlotTypes("POSTFIX_INGREDIENT_3", 12, SFEnchantmentConstants$EnchantmentType.POSTFIX, SFEnchantmentConstants$SlotType.INGREDIENT_3);
        hgs = SFEnchantmentConstants$EnchantmentSlotTypes.chj();
        ListOfValue = Collections.unmodifiableList(Arrays.asList((SFEnchantmentConstants$EnchantmentSlotTypes[])SFEnchantmentConstants$EnchantmentSlotTypes.class.getEnumConstants()));
    }
}

