// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

public final class SFComponentSortableList$CROSS_AXIS_RESIZE_MODE
extends Enum {
    public static final /* enum */ SFComponentSortableList$CROSS_AXIS_RESIZE_MODE NONE = new SFComponentSortableList$CROSS_AXIS_RESIZE_MODE("NONE", 0);
    public static final /* enum */ SFComponentSortableList$CROSS_AXIS_RESIZE_MODE RESIZE_CHILDREN_ON_CROSS_AXIS = new SFComponentSortableList$CROSS_AXIS_RESIZE_MODE("RESIZE_CHILDREN_ON_CROSS_AXIS", 1);
    public static final /* enum */ SFComponentSortableList$CROSS_AXIS_RESIZE_MODE RESIZE_CROSS_AXIS_TO_LARGEST_CHILD = new SFComponentSortableList$CROSS_AXIS_RESIZE_MODE("RESIZE_CROSS_AXIS_TO_LARGEST_CHILD", 2);
    private static final /* synthetic */ SFComponentSortableList$CROSS_AXIS_RESIZE_MODE[] bajv;

    public static SFComponentSortableList$CROSS_AXIS_RESIZE_MODE[] values() {
        return (SFComponentSortableList$CROSS_AXIS_RESIZE_MODE[])bajv.clone();
    }

    public static SFComponentSortableList$CROSS_AXIS_RESIZE_MODE valueOf(String string) {
        return Enum.valueOf(SFComponentSortableList$CROSS_AXIS_RESIZE_MODE.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponentSortableList$CROSS_AXIS_RESIZE_MODE() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFComponentSortableList$CROSS_AXIS_RESIZE_MODE[] ppd() {
        return new SFComponentSortableList$CROSS_AXIS_RESIZE_MODE[]{NONE, RESIZE_CHILDREN_ON_CROSS_AXIS, RESIZE_CROSS_AXIS_TO_LARGEST_CHILD};
    }

    static {
        bajv = SFComponentSortableList$CROSS_AXIS_RESIZE_MODE.ppd();
    }
}

