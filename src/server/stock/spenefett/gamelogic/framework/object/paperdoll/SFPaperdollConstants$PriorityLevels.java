// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.paperdoll;

public enum SFPaperdollConstants$PriorityLevels {
    NAKED(0),
    VISUAL_FEATURE_UNDER_HELMET(1),
    VISUAL_FEATURE_WITH_HALF_HELMET(2),
    CLOTHING(3),
    SMALL_ARMOR(4),
    LARGE_ARMOR(5),
    ROBE(6);

    private final int Value;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFPaperdollConstants$PriorityLevels() {
        void var3_1;
        this.Value = var3_1;
    }

    public int getValue() {
        return this.Value;
    }
}

