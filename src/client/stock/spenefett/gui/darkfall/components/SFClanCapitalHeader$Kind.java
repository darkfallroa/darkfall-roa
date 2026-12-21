// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.components;

public final class SFClanCapitalHeader$Kind
extends Enum {
    public static final /* enum */ SFClanCapitalHeader$Kind NONE = new SFClanCapitalHeader$Kind("NONE", 0);
    public static final /* enum */ SFClanCapitalHeader$Kind NEAR = new SFClanCapitalHeader$Kind("NEAR", 1);
    public static final /* enum */ SFClanCapitalHeader$Kind PENDING = new SFClanCapitalHeader$Kind("PENDING", 2);
    public static final /* enum */ SFClanCapitalHeader$Kind CLEARED = new SFClanCapitalHeader$Kind("CLEARED", 3);
    private static final /* synthetic */ SFClanCapitalHeader$Kind[] csxi;

    public static SFClanCapitalHeader$Kind[] values() {
        return (SFClanCapitalHeader$Kind[])csxi.clone();
    }

    public static SFClanCapitalHeader$Kind valueOf(String string) {
        return Enum.valueOf(SFClanCapitalHeader$Kind.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFClanCapitalHeader$Kind() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFClanCapitalHeader$Kind[] ybf() {
        return new SFClanCapitalHeader$Kind[]{NONE, NEAR, PENDING, CLEARED};
    }

    static {
        csxi = SFClanCapitalHeader$Kind.ybf();
    }
}

