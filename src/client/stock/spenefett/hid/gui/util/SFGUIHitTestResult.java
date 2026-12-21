// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.hid.gui.util;

public final class SFGUIHitTestResult
extends Enum {
    public static final /* enum */ SFGUIHitTestResult HT_NONE = new SFGUIHitTestResult("HT_NONE", 0);
    public static final /* enum */ SFGUIHitTestResult HT_NONCLIENT = new SFGUIHitTestResult("HT_NONCLIENT", 1);
    public static final /* enum */ SFGUIHitTestResult HT_CLIENT = new SFGUIHitTestResult("HT_CLIENT", 2);
    private static final /* synthetic */ SFGUIHitTestResult[] bcma;

    public static SFGUIHitTestResult[] values() {
        return (SFGUIHitTestResult[])bcma.clone();
    }

    public static SFGUIHitTestResult valueOf(String string) {
        return Enum.valueOf(SFGUIHitTestResult.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFGUIHitTestResult() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFGUIHitTestResult[] qem() {
        return new SFGUIHitTestResult[]{HT_NONE, HT_NONCLIENT, HT_CLIENT};
    }

    static {
        bcma = SFGUIHitTestResult.qem();
    }
}

