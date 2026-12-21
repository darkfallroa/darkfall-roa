// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.session;

public final class SFContextSession$States
extends Enum {
    public static final /* enum */ SFContextSession$States IDLE = new SFContextSession$States("IDLE", 0);
    public static final /* enum */ SFContextSession$States AWAITING_COMMAND_LIST = new SFContextSession$States("AWAITING_COMMAND_LIST", 1);
    public static final /* enum */ SFContextSession$States AWAITING_REQUESTING_COMMAND_LIST = new SFContextSession$States("AWAITING_REQUESTING_COMMAND_LIST", 2);
    public static final /* enum */ SFContextSession$States AWAITING_SENDING_COMMAND = new SFContextSession$States("AWAITING_SENDING_COMMAND", 3);
    private static final /* synthetic */ SFContextSession$States[] vqo;

    public static SFContextSession$States[] values() {
        return (SFContextSession$States[])vqo.clone();
    }

    public static SFContextSession$States valueOf(String string) {
        return Enum.valueOf(SFContextSession$States.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFContextSession$States() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFContextSession$States[] iiy() {
        return new SFContextSession$States[]{IDLE, AWAITING_COMMAND_LIST, AWAITING_REQUESTING_COMMAND_LIST, AWAITING_SENDING_COMMAND};
    }

    static {
        vqo = SFContextSession$States.iiy();
    }
}

