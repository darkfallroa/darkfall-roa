// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

public final class SFCraftingQuestIndicator$Indicators
extends Enum {
    public static final /* enum */ SFCraftingQuestIndicator$Indicators CRAFTING = new SFCraftingQuestIndicator$Indicators("CRAFTING", 0);
    public static final /* enum */ SFCraftingQuestIndicator$Indicators LOOT_BAG = new SFCraftingQuestIndicator$Indicators("LOOT_BAG", 1);
    public static final /* enum */ SFCraftingQuestIndicator$Indicators BANK_DEPOSIT = new SFCraftingQuestIndicator$Indicators("BANK_DEPOSIT", 2);
    public static final /* enum */ SFCraftingQuestIndicator$Indicators HOTBAR_SLOT = new SFCraftingQuestIndicator$Indicators("HOTBAR_SLOT", 3);
    public static final /* enum */ SFCraftingQuestIndicator$Indicators RECALL_BUTTON = new SFCraftingQuestIndicator$Indicators("RECALL_BUTTON", 4);
    private static final /* synthetic */ SFCraftingQuestIndicator$Indicators[] crah;

    public static SFCraftingQuestIndicator$Indicators[] values() {
        return (SFCraftingQuestIndicator$Indicators[])crah.clone();
    }

    public static SFCraftingQuestIndicator$Indicators valueOf(String string) {
        return Enum.valueOf(SFCraftingQuestIndicator$Indicators.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFCraftingQuestIndicator$Indicators() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFCraftingQuestIndicator$Indicators[] xrw() {
        return new SFCraftingQuestIndicator$Indicators[]{CRAFTING, LOOT_BAG, BANK_DEPOSIT, HOTBAR_SLOT, RECALL_BUTTON};
    }

    static {
        crah = SFCraftingQuestIndicator$Indicators.xrw();
    }
}

