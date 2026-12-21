// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util;

public final class SFPersistentStore$Direction
extends Enum {
    public static final /* enum */ SFPersistentStore$Direction INPUT = new SFPersistentStore$Direction("INPUT", 0);
    public static final /* enum */ SFPersistentStore$Direction OUTPUT = new SFPersistentStore$Direction("OUTPUT", 1);
    private static final /* synthetic */ SFPersistentStore$Direction[] btjx;

    public static SFPersistentStore$Direction[] values() {
        return (SFPersistentStore$Direction[])btjx.clone();
    }

    public static SFPersistentStore$Direction valueOf(String string) {
        return Enum.valueOf(SFPersistentStore$Direction.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFPersistentStore$Direction() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFPersistentStore$Direction[] shc() {
        return new SFPersistentStore$Direction[]{INPUT, OUTPUT};
    }

    static {
        btjx = SFPersistentStore$Direction.shc();
    }
}

