// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.attribute;

public final class SFAttributeTypes$DropTypes
extends Enum {
    public static final /* enum */ SFAttributeTypes$DropTypes NO_DROP_NO_TRADE = new SFAttributeTypes$DropTypes("NO_DROP_NO_TRADE", 0);
    public static final /* enum */ SFAttributeTypes$DropTypes NO_DROP_ON_DEATH = new SFAttributeTypes$DropTypes("NO_DROP_ON_DEATH", 1);
    public static final /* enum */ SFAttributeTypes$DropTypes NO_DROP_ON_EQUIP = new SFAttributeTypes$DropTypes("NO_DROP_ON_EQUIP", 2);
    public static final /* enum */ SFAttributeTypes$DropTypes FULL_DROP = new SFAttributeTypes$DropTypes("FULL_DROP", 3);
    public static final /* enum */ SFAttributeTypes$DropTypes ALWAYS_DROP_IGNORING_RULES = new SFAttributeTypes$DropTypes("ALWAYS_DROP_IGNORING_RULES", 4);
    private static final /* synthetic */ SFAttributeTypes$DropTypes[] cxe;

    public static SFAttributeTypes$DropTypes[] values() {
        return (SFAttributeTypes$DropTypes[])cxe.clone();
    }

    public static SFAttributeTypes$DropTypes valueOf(String string) {
        return Enum.valueOf(SFAttributeTypes$DropTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAttributeTypes$DropTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAttributeTypes$DropTypes[] anz() {
        return new SFAttributeTypes$DropTypes[]{NO_DROP_NO_TRADE, NO_DROP_ON_DEATH, NO_DROP_ON_EQUIP, FULL_DROP, ALWAYS_DROP_IGNORING_RULES};
    }

    static {
        cxe = SFAttributeTypes$DropTypes.anz();
    }
}

