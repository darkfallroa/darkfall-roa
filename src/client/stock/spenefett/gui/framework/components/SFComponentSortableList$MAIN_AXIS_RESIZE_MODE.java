// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

public final class SFComponentSortableList$MAIN_AXIS_RESIZE_MODE
extends Enum {
    public static final /* enum */ SFComponentSortableList$MAIN_AXIS_RESIZE_MODE NONE = new SFComponentSortableList$MAIN_AXIS_RESIZE_MODE("NONE", 0);
    public static final /* enum */ SFComponentSortableList$MAIN_AXIS_RESIZE_MODE RESIZE_TO_FIT_ALL_CHILDREN = new SFComponentSortableList$MAIN_AXIS_RESIZE_MODE("RESIZE_TO_FIT_ALL_CHILDREN", 1);
    private static final /* synthetic */ SFComponentSortableList$MAIN_AXIS_RESIZE_MODE[] bajw;

    public static SFComponentSortableList$MAIN_AXIS_RESIZE_MODE[] values() {
        return (SFComponentSortableList$MAIN_AXIS_RESIZE_MODE[])bajw.clone();
    }

    public static SFComponentSortableList$MAIN_AXIS_RESIZE_MODE valueOf(String string) {
        return Enum.valueOf(SFComponentSortableList$MAIN_AXIS_RESIZE_MODE.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponentSortableList$MAIN_AXIS_RESIZE_MODE() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFComponentSortableList$MAIN_AXIS_RESIZE_MODE[] ppe() {
        return new SFComponentSortableList$MAIN_AXIS_RESIZE_MODE[]{NONE, RESIZE_TO_FIT_ALL_CHILDREN};
    }

    static {
        bajw = SFComponentSortableList$MAIN_AXIS_RESIZE_MODE.ppe();
    }
}

