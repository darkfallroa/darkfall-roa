// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol;

public final class SFGamelogicServerStatus$States
extends Enum {
    public static final /* enum */ SFGamelogicServerStatus$States INITIALIZED = new SFGamelogicServerStatus$States("INITIALIZED", 0);
    public static final /* enum */ SFGamelogicServerStatus$States PERSISTENCE_LOADED = new SFGamelogicServerStatus$States("PERSISTENCE_LOADED", 1);
    private static final /* synthetic */ SFGamelogicServerStatus$States[] dmc;

    public static SFGamelogicServerStatus$States[] values() {
        return (SFGamelogicServerStatus$States[])dmc.clone();
    }

    public static SFGamelogicServerStatus$States valueOf(String string) {
        return Enum.valueOf(SFGamelogicServerStatus$States.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFGamelogicServerStatus$States() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFGamelogicServerStatus$States[] att() {
        return new SFGamelogicServerStatus$States[]{INITIALIZED, PERSISTENCE_LOADED};
    }

    static {
        dmc = SFGamelogicServerStatus$States.att();
    }
}

