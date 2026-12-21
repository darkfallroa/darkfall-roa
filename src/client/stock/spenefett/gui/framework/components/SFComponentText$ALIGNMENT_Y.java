// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

public final class SFComponentText$ALIGNMENT_Y
extends Enum {
    public static final /* enum */ SFComponentText$ALIGNMENT_Y TOP = new SFComponentText$ALIGNMENT_Y("TOP", 0);
    public static final /* enum */ SFComponentText$ALIGNMENT_Y BOTTOM = new SFComponentText$ALIGNMENT_Y("BOTTOM", 1);
    public static final /* enum */ SFComponentText$ALIGNMENT_Y MIDDLE = new SFComponentText$ALIGNMENT_Y("MIDDLE", 2);
    private static final /* synthetic */ SFComponentText$ALIGNMENT_Y[] bapy;

    public static SFComponentText$ALIGNMENT_Y[] values() {
        return (SFComponentText$ALIGNMENT_Y[])bapy.clone();
    }

    public static SFComponentText$ALIGNMENT_Y valueOf(String string) {
        return Enum.valueOf(SFComponentText$ALIGNMENT_Y.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponentText$ALIGNMENT_Y() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFComponentText$ALIGNMENT_Y[] pqt() {
        return new SFComponentText$ALIGNMENT_Y[]{TOP, BOTTOM, MIDDLE};
    }

    static {
        bapy = SFComponentText$ALIGNMENT_Y.pqt();
    }
}

