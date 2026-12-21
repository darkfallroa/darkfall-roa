// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components.NewWindowComponents;

public final class SFComponentFlexList$ORIENTATION
extends Enum {
    public static final /* enum */ SFComponentFlexList$ORIENTATION HORIZONTAL = new SFComponentFlexList$ORIENTATION("HORIZONTAL", 0);
    public static final /* enum */ SFComponentFlexList$ORIENTATION VERTICAL = new SFComponentFlexList$ORIENTATION("VERTICAL", 1);
    private static final /* synthetic */ SFComponentFlexList$ORIENTATION[] ayaa;

    public static SFComponentFlexList$ORIENTATION[] values() {
        return (SFComponentFlexList$ORIENTATION[])ayaa.clone();
    }

    public static SFComponentFlexList$ORIENTATION valueOf(String string) {
        return Enum.valueOf(SFComponentFlexList$ORIENTATION.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponentFlexList$ORIENTATION() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFComponentFlexList$ORIENTATION[] pel() {
        return new SFComponentFlexList$ORIENTATION[]{HORIZONTAL, VERTICAL};
    }

    static {
        ayaa = SFComponentFlexList$ORIENTATION.pel();
    }
}

