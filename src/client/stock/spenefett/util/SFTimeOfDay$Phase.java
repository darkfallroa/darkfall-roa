// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util;

public final class SFTimeOfDay$Phase
extends Enum {
    public static final /* enum */ SFTimeOfDay$Phase DAWN = new SFTimeOfDay$Phase("DAWN", 0);
    public static final /* enum */ SFTimeOfDay$Phase DAY = new SFTimeOfDay$Phase("DAY", 1);
    public static final /* enum */ SFTimeOfDay$Phase DUSK = new SFTimeOfDay$Phase("DUSK", 2);
    public static final /* enum */ SFTimeOfDay$Phase NIGHT = new SFTimeOfDay$Phase("NIGHT", 3);
    private static final /* synthetic */ SFTimeOfDay$Phase[] cykh;

    public static SFTimeOfDay$Phase[] values() {
        return (SFTimeOfDay$Phase[])cykh.clone();
    }

    public static SFTimeOfDay$Phase valueOf(String string) {
        return Enum.valueOf(SFTimeOfDay$Phase.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFTimeOfDay$Phase() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFTimeOfDay$Phase[] yrx() {
        return new SFTimeOfDay$Phase[]{DAWN, DAY, DUSK, NIGHT};
    }

    static {
        cykh = SFTimeOfDay$Phase.yrx();
    }
}

