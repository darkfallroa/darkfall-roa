// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object;

public final class SFObject$States
extends Enum {
    public static final /* enum */ SFObject$States UNINITIALIZED = new SFObject$States("UNINITIALIZED", 0);
    public static final /* enum */ SFObject$States INITIALIZED = new SFObject$States("INITIALIZED", 1);
    public static final /* enum */ SFObject$States LOAD = new SFObject$States("LOAD", 2);
    public static final /* enum */ SFObject$States READY = new SFObject$States("READY", 3);
    public static final /* enum */ SFObject$States RUNNING = new SFObject$States("RUNNING", 4);
    public static final /* enum */ SFObject$States PREPARE_FOR_CLEANUP = new SFObject$States("PREPARE_FOR_CLEANUP", 5);
    public static final /* enum */ SFObject$States CLEANUP = new SFObject$States("CLEANUP", 6);
    private static final /* synthetic */ SFObject$States[] hrs;

    public static SFObject$States[] values() {
        return (SFObject$States[])hrs.clone();
    }

    public static SFObject$States valueOf(String string) {
        return Enum.valueOf(SFObject$States.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFObject$States() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFObject$States[] coa() {
        return new SFObject$States[]{UNINITIALIZED, INITIALIZED, LOAD, READY, RUNNING, PREPARE_FOR_CLEANUP, CLEANUP};
    }

    static {
        hrs = SFObject$States.coa();
    }
}

