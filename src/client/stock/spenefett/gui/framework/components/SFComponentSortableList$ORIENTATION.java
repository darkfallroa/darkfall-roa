// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

public final class SFComponentSortableList$ORIENTATION
extends Enum {
    public static final /* enum */ SFComponentSortableList$ORIENTATION HORIZONTAL = new SFComponentSortableList$ORIENTATION("HORIZONTAL", 0);
    public static final /* enum */ SFComponentSortableList$ORIENTATION VERTICAL = new SFComponentSortableList$ORIENTATION("VERTICAL", 1);
    private static final /* synthetic */ SFComponentSortableList$ORIENTATION[] bajx;

    public static SFComponentSortableList$ORIENTATION[] values() {
        return (SFComponentSortableList$ORIENTATION[])bajx.clone();
    }

    public static SFComponentSortableList$ORIENTATION valueOf(String string) {
        return Enum.valueOf(SFComponentSortableList$ORIENTATION.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponentSortableList$ORIENTATION() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFComponentSortableList$ORIENTATION[] ppf() {
        return new SFComponentSortableList$ORIENTATION[]{HORIZONTAL, VERTICAL};
    }

    static {
        bajx = SFComponentSortableList$ORIENTATION.ppf();
    }
}

