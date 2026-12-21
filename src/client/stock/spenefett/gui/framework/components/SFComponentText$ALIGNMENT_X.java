// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

public final class SFComponentText$ALIGNMENT_X
extends Enum {
    public static final /* enum */ SFComponentText$ALIGNMENT_X LEFT = new SFComponentText$ALIGNMENT_X("LEFT", 0);
    public static final /* enum */ SFComponentText$ALIGNMENT_X RIGHT = new SFComponentText$ALIGNMENT_X("RIGHT", 1);
    public static final /* enum */ SFComponentText$ALIGNMENT_X CENTER = new SFComponentText$ALIGNMENT_X("CENTER", 2);
    private static final /* synthetic */ SFComponentText$ALIGNMENT_X[] bapx;

    public static SFComponentText$ALIGNMENT_X[] values() {
        return (SFComponentText$ALIGNMENT_X[])bapx.clone();
    }

    public static SFComponentText$ALIGNMENT_X valueOf(String string) {
        return Enum.valueOf(SFComponentText$ALIGNMENT_X.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponentText$ALIGNMENT_X() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFComponentText$ALIGNMENT_X[] pqs() {
        return new SFComponentText$ALIGNMENT_X[]{LEFT, RIGHT, CENTER};
    }

    static {
        bapx = SFComponentText$ALIGNMENT_X.pqs();
    }
}

