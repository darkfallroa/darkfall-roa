// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol;

public final class SFCharacterConnectionManager$States
extends Enum {
    public static final /* enum */ SFCharacterConnectionManager$States LOGGING_IN = new SFCharacterConnectionManager$States("LOGGING_IN", 0);
    public static final /* enum */ SFCharacterConnectionManager$States LOGGED_IN = new SFCharacterConnectionManager$States("LOGGED_IN", 1);
    public static final /* enum */ SFCharacterConnectionManager$States LOGGING_OUT = new SFCharacterConnectionManager$States("LOGGING_OUT", 2);
    public static final /* enum */ SFCharacterConnectionManager$States LOGGED_OUT = new SFCharacterConnectionManager$States("LOGGED_OUT", 3);
    public static final /* enum */ SFCharacterConnectionManager$States INITIALIZING = new SFCharacterConnectionManager$States("INITIALIZING", 4);
    private static final /* synthetic */ SFCharacterConnectionManager$States[] dck;

    public static SFCharacterConnectionManager$States[] values() {
        return (SFCharacterConnectionManager$States[])dck.clone();
    }

    public static SFCharacterConnectionManager$States valueOf(String string) {
        return Enum.valueOf(SFCharacterConnectionManager$States.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFCharacterConnectionManager$States() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFCharacterConnectionManager$States[] arx() {
        return new SFCharacterConnectionManager$States[]{LOGGING_IN, LOGGED_IN, LOGGING_OUT, LOGGED_OUT, INITIALIZING};
    }

    static {
        dck = SFCharacterConnectionManager$States.arx();
    }
}

