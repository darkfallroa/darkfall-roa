// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.ai_tools;

public final class SFInventoryFixer$SFInventoryFixerAction
extends Enum {
    public static final /* enum */ SFInventoryFixer$SFInventoryFixerAction FORMAT = new SFInventoryFixer$SFInventoryFixerAction("FORMAT", 0);
    public static final /* enum */ SFInventoryFixer$SFInventoryFixerAction MODULATE = new SFInventoryFixer$SFInventoryFixerAction("MODULATE", 1);
    public static final /* enum */ SFInventoryFixer$SFInventoryFixerAction PROBABILITY = new SFInventoryFixer$SFInventoryFixerAction("PROBABILITY", 2);
    public static final /* enum */ SFInventoryFixer$SFInventoryFixerAction QUANTITY = new SFInventoryFixer$SFInventoryFixerAction("QUANTITY", 3);
    public static final /* enum */ SFInventoryFixer$SFInventoryFixerAction UNMODULATE = new SFInventoryFixer$SFInventoryFixerAction("UNMODULATE", 4);
    private static final /* synthetic */ SFInventoryFixer$SFInventoryFixerAction[] iat;

    public static SFInventoryFixer$SFInventoryFixerAction[] values() {
        return (SFInventoryFixer$SFInventoryFixerAction[])iat.clone();
    }

    public static SFInventoryFixer$SFInventoryFixerAction valueOf(String string) {
        return Enum.valueOf(SFInventoryFixer$SFInventoryFixerAction.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFInventoryFixer$SFInventoryFixerAction() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFInventoryFixer$SFInventoryFixerAction[] cqb() {
        return new SFInventoryFixer$SFInventoryFixerAction[]{FORMAT, MODULATE, PROBABILITY, QUANTITY, UNMODULATE};
    }

    static {
        iat = SFInventoryFixer$SFInventoryFixerAction.cqb();
    }
}

