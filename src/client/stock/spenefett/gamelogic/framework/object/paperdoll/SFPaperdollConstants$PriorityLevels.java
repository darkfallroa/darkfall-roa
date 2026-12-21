// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.paperdoll;

final class SFPaperdollConstants$PriorityLevels
extends Enum {
    public static final /* enum */ SFPaperdollConstants$PriorityLevels NAKED = new SFPaperdollConstants$PriorityLevels("NAKED", 0, 0);
    public static final /* enum */ SFPaperdollConstants$PriorityLevels VISUAL_FEATURE_UNDER_HELMET = new SFPaperdollConstants$PriorityLevels("VISUAL_FEATURE_UNDER_HELMET", 1, 1);
    public static final /* enum */ SFPaperdollConstants$PriorityLevels VISUAL_FEATURE_WITH_HALF_HELMET = new SFPaperdollConstants$PriorityLevels("VISUAL_FEATURE_WITH_HALF_HELMET", 2, 2);
    public static final /* enum */ SFPaperdollConstants$PriorityLevels CLOTHING = new SFPaperdollConstants$PriorityLevels("CLOTHING", 3, 3);
    public static final /* enum */ SFPaperdollConstants$PriorityLevels SMALL_ARMOR = new SFPaperdollConstants$PriorityLevels("SMALL_ARMOR", 4, 4);
    public static final /* enum */ SFPaperdollConstants$PriorityLevels LARGE_ARMOR = new SFPaperdollConstants$PriorityLevels("LARGE_ARMOR", 5, 5);
    public static final /* enum */ SFPaperdollConstants$PriorityLevels ROBE = new SFPaperdollConstants$PriorityLevels("ROBE", 6, 6);
    private final int qpq;
    private static final /* synthetic */ SFPaperdollConstants$PriorityLevels[] qpr;

    public static SFPaperdollConstants$PriorityLevels[] values() {
        return (SFPaperdollConstants$PriorityLevels[])qpr.clone();
    }

    public static SFPaperdollConstants$PriorityLevels valueOf(String string) {
        return Enum.valueOf(SFPaperdollConstants$PriorityLevels.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFPaperdollConstants$PriorityLevels() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.qpq = var3_1;
    }

    public int getValue() {
        return this.qpq;
    }

    private static /* synthetic */ SFPaperdollConstants$PriorityLevels[] gsc() {
        return new SFPaperdollConstants$PriorityLevels[]{NAKED, VISUAL_FEATURE_UNDER_HELMET, VISUAL_FEATURE_WITH_HALF_HELMET, CLOTHING, SMALL_ARMOR, LARGE_ARMOR, ROBE};
    }

    static {
        qpr = SFPaperdollConstants$PriorityLevels.gsc();
    }
}

