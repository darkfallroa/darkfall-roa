// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.enchantment;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class SFEnchantmentConstants$EnchantmentType
extends Enum {
    public static final /* enum */ SFEnchantmentConstants$EnchantmentType CRAFTING1 = new SFEnchantmentConstants$EnchantmentType("CRAFTING1", 0, 1440);
    public static final /* enum */ SFEnchantmentConstants$EnchantmentType CRAFTING2 = new SFEnchantmentConstants$EnchantmentType("CRAFTING2", 1, 1456);
    public static final /* enum */ SFEnchantmentConstants$EnchantmentType INHERENT = new SFEnchantmentConstants$EnchantmentType("INHERENT", 2, 1568);
    public static final /* enum */ SFEnchantmentConstants$EnchantmentType PREFIX = new SFEnchantmentConstants$EnchantmentType("PREFIX", 3, 1600);
    public static final /* enum */ SFEnchantmentConstants$EnchantmentType POSTFIX = new SFEnchantmentConstants$EnchantmentType("POSTFIX", 4, 1584);
    public static final /* enum */ SFEnchantmentConstants$EnchantmentType TRANSMUTATION = new SFEnchantmentConstants$EnchantmentType("TRANSMUTATION", 5, 1616);
    public static final /* enum */ SFEnchantmentConstants$EnchantmentType PROCEFFECT = new SFEnchantmentConstants$EnchantmentType("PROCEFFECT", 6, 1482);
    public static final /* enum */ SFEnchantmentConstants$EnchantmentType GEM = new SFEnchantmentConstants$EnchantmentType("GEM", 7, 1483);
    public static final /* enum */ SFEnchantmentConstants$EnchantmentType DAMAGEMULT = new SFEnchantmentConstants$EnchantmentType("DAMAGEMULT", 8, 1467);
    public static final /* enum */ SFEnchantmentConstants$EnchantmentType HASTEMULT = new SFEnchantmentConstants$EnchantmentType("HASTEMULT", 9, 1450);
    public static final /* enum */ SFEnchantmentConstants$EnchantmentType EFFMULT = new SFEnchantmentConstants$EnchantmentType("EFFMULT", 10, 1451);
    public static final /* enum */ SFEnchantmentConstants$EnchantmentType DURMULT = new SFEnchantmentConstants$EnchantmentType("DURMULT", 11, 1468);
    public final int AttributeType;
    public static final List ListOfValue;
    private static final /* synthetic */ SFEnchantmentConstants$EnchantmentType[] hgu;

    public static SFEnchantmentConstants$EnchantmentType[] values() {
        return (SFEnchantmentConstants$EnchantmentType[])hgu.clone();
    }

    public static SFEnchantmentConstants$EnchantmentType valueOf(String string) {
        return Enum.valueOf(SFEnchantmentConstants$EnchantmentType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFEnchantmentConstants$EnchantmentType() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.AttributeType = var3_1;
    }

    private static /* synthetic */ SFEnchantmentConstants$EnchantmentType[] chk() {
        return new SFEnchantmentConstants$EnchantmentType[]{CRAFTING1, CRAFTING2, INHERENT, PREFIX, POSTFIX, TRANSMUTATION, PROCEFFECT, GEM, DAMAGEMULT, HASTEMULT, EFFMULT, DURMULT};
    }

    static {
        hgu = SFEnchantmentConstants$EnchantmentType.chk();
        ListOfValue = Collections.unmodifiableList(Arrays.asList((SFEnchantmentConstants$EnchantmentType[])SFEnchantmentConstants$EnchantmentType.class.getEnumConstants()));
    }
}

