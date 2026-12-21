// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.components;

public final class SFComponentTextScroller$VerticalOrdering
extends Enum {
    public static final /* enum */ SFComponentTextScroller$VerticalOrdering ORDERING_INSERT_TOP = new SFComponentTextScroller$VerticalOrdering("ORDERING_INSERT_TOP", 0);
    public static final /* enum */ SFComponentTextScroller$VerticalOrdering ORDERING_INSERT_BOTTOM = new SFComponentTextScroller$VerticalOrdering("ORDERING_INSERT_BOTTOM", 1);
    private static final /* synthetic */ SFComponentTextScroller$VerticalOrdering[] asvf;

    public static SFComponentTextScroller$VerticalOrdering[] values() {
        return (SFComponentTextScroller$VerticalOrdering[])asvf.clone();
    }

    public static SFComponentTextScroller$VerticalOrdering valueOf(String string) {
        return Enum.valueOf(SFComponentTextScroller$VerticalOrdering.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponentTextScroller$VerticalOrdering() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFComponentTextScroller$VerticalOrdering[] nqo() {
        return new SFComponentTextScroller$VerticalOrdering[]{ORDERING_INSERT_TOP, ORDERING_INSERT_BOTTOM};
    }

    static {
        asvf = SFComponentTextScroller$VerticalOrdering.nqo();
    }
}

