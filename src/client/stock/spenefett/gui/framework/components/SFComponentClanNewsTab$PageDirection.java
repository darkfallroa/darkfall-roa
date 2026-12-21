// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

public final class SFComponentClanNewsTab$PageDirection
extends Enum {
    public static final /* enum */ SFComponentClanNewsTab$PageDirection forward = new SFComponentClanNewsTab$PageDirection("forward", 0);
    public static final /* enum */ SFComponentClanNewsTab$PageDirection backward = new SFComponentClanNewsTab$PageDirection("backward", 1);
    private static final /* synthetic */ SFComponentClanNewsTab$PageDirection[] azis;

    public static SFComponentClanNewsTab$PageDirection[] values() {
        return (SFComponentClanNewsTab$PageDirection[])azis.clone();
    }

    public static SFComponentClanNewsTab$PageDirection valueOf(String string) {
        return Enum.valueOf(SFComponentClanNewsTab$PageDirection.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponentClanNewsTab$PageDirection() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFComponentClanNewsTab$PageDirection[] pjq() {
        return new SFComponentClanNewsTab$PageDirection[]{forward, backward};
    }

    static {
        azis = SFComponentClanNewsTab$PageDirection.pjq();
    }
}

