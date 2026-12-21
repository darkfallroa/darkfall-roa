// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.objectspace;

public final class SFSystemObjectSpace$States
extends Enum {
    public static final /* enum */ SFSystemObjectSpace$States STATE_IDLE = new SFSystemObjectSpace$States("STATE_IDLE", 0);
    public static final /* enum */ SFSystemObjectSpace$States STATE_LOGGED_IN = new SFSystemObjectSpace$States("STATE_LOGGED_IN", 1);
    public static final /* enum */ SFSystemObjectSpace$States STATE_SYNCHRONIZING = new SFSystemObjectSpace$States("STATE_SYNCHRONIZING", 2);
    public static final /* enum */ SFSystemObjectSpace$States STATE_PLAYING = new SFSystemObjectSpace$States("STATE_PLAYING", 3);
    public static final /* enum */ SFSystemObjectSpace$States STATE_LOGGED_OUT = new SFSystemObjectSpace$States("STATE_LOGGED_OUT", 4);
    private static final /* synthetic */ SFSystemObjectSpace$States[] aalm;

    public static SFSystemObjectSpace$States[] values() {
        return (SFSystemObjectSpace$States[])aalm.clone();
    }

    public static SFSystemObjectSpace$States valueOf(String string) {
        return Enum.valueOf(SFSystemObjectSpace$States.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSystemObjectSpace$States() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFSystemObjectSpace$States[] kdo() {
        return new SFSystemObjectSpace$States[]{STATE_IDLE, STATE_LOGGED_IN, STATE_SYNCHRONIZING, STATE_PLAYING, STATE_LOGGED_OUT};
    }

    static {
        aalm = SFSystemObjectSpace$States.kdo();
    }
}

