// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components.NewWindowComponents;

public final class SFComponentFlexList$MAIN_AXIS_RESIZE_MODE
extends Enum {
    public static final /* enum */ SFComponentFlexList$MAIN_AXIS_RESIZE_MODE NONE = new SFComponentFlexList$MAIN_AXIS_RESIZE_MODE("NONE", 0);
    public static final /* enum */ SFComponentFlexList$MAIN_AXIS_RESIZE_MODE RESIZE_TO_FIT_ALL_CHILDREN = new SFComponentFlexList$MAIN_AXIS_RESIZE_MODE("RESIZE_TO_FIT_ALL_CHILDREN", 1);
    private static final /* synthetic */ SFComponentFlexList$MAIN_AXIS_RESIZE_MODE[] axzz;

    public static SFComponentFlexList$MAIN_AXIS_RESIZE_MODE[] values() {
        return (SFComponentFlexList$MAIN_AXIS_RESIZE_MODE[])axzz.clone();
    }

    public static SFComponentFlexList$MAIN_AXIS_RESIZE_MODE valueOf(String string) {
        return Enum.valueOf(SFComponentFlexList$MAIN_AXIS_RESIZE_MODE.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponentFlexList$MAIN_AXIS_RESIZE_MODE() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFComponentFlexList$MAIN_AXIS_RESIZE_MODE[] pek() {
        return new SFComponentFlexList$MAIN_AXIS_RESIZE_MODE[]{NONE, RESIZE_TO_FIT_ALL_CHILDREN};
    }

    static {
        axzz = SFComponentFlexList$MAIN_AXIS_RESIZE_MODE.pek();
    }
}

