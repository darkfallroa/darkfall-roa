// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components.NewWindowComponents;

public final class SFComponentFlexList$CROSS_AXIS_RESIZE_MODE
extends Enum {
    public static final /* enum */ SFComponentFlexList$CROSS_AXIS_RESIZE_MODE NONE = new SFComponentFlexList$CROSS_AXIS_RESIZE_MODE("NONE", 0);
    public static final /* enum */ SFComponentFlexList$CROSS_AXIS_RESIZE_MODE RESIZE_CHILDREN_ON_CROSS_AXIS = new SFComponentFlexList$CROSS_AXIS_RESIZE_MODE("RESIZE_CHILDREN_ON_CROSS_AXIS", 1);
    public static final /* enum */ SFComponentFlexList$CROSS_AXIS_RESIZE_MODE RESIZE_CROSS_AXIS_TO_LARGEST_CHILD = new SFComponentFlexList$CROSS_AXIS_RESIZE_MODE("RESIZE_CROSS_AXIS_TO_LARGEST_CHILD", 2);
    private static final /* synthetic */ SFComponentFlexList$CROSS_AXIS_RESIZE_MODE[] axzy;

    public static SFComponentFlexList$CROSS_AXIS_RESIZE_MODE[] values() {
        return (SFComponentFlexList$CROSS_AXIS_RESIZE_MODE[])axzy.clone();
    }

    public static SFComponentFlexList$CROSS_AXIS_RESIZE_MODE valueOf(String string) {
        return Enum.valueOf(SFComponentFlexList$CROSS_AXIS_RESIZE_MODE.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponentFlexList$CROSS_AXIS_RESIZE_MODE() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFComponentFlexList$CROSS_AXIS_RESIZE_MODE[] pej() {
        return new SFComponentFlexList$CROSS_AXIS_RESIZE_MODE[]{NONE, RESIZE_CHILDREN_ON_CROSS_AXIS, RESIZE_CROSS_AXIS_TO_LARGEST_CHILD};
    }

    static {
        axzy = SFComponentFlexList$CROSS_AXIS_RESIZE_MODE.pej();
    }
}

