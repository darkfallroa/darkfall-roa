// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.enchantment;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public enum SFEnchantmentConstants$EnchantmentType {
    CRAFTING1(1440),
    CRAFTING2(1456),
    INHERENT(1568),
    PREFIX(1600),
    POSTFIX(1584),
    TRANSMUTATION(1616);

    public final int AttributeType;
    public static final List ListOfValue;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFEnchantmentConstants$EnchantmentType() {
        void var3_1;
        this.AttributeType = var3_1;
    }

    static {
        ListOfValue = Collections.unmodifiableList(Arrays.asList(SFEnchantmentConstants$EnchantmentType.class.getEnumConstants()));
    }
}

