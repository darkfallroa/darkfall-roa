// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.session;

public final class SFSessionHandler$States
extends Enum {
    public static final /* enum */ SFSessionHandler$States NO_SESSION = new SFSessionHandler$States("NO_SESSION", 0);
    public static final /* enum */ SFSessionHandler$States AWAITING_INVITATION_RESPONSE = new SFSessionHandler$States("AWAITING_INVITATION_RESPONSE", 1);
    public static final /* enum */ SFSessionHandler$States SESSION_STARTED = new SFSessionHandler$States("SESSION_STARTED", 2);
    public static final /* enum */ SFSessionHandler$States AWAITING_END_RESPONSE = new SFSessionHandler$States("AWAITING_END_RESPONSE", 3);
    public static final /* enum */ SFSessionHandler$States SESSION_STOPPED = new SFSessionHandler$States("SESSION_STOPPED", 4);
    private static final /* synthetic */ SFSessionHandler$States[] vsi;

    public static SFSessionHandler$States[] values() {
        return (SFSessionHandler$States[])vsi.clone();
    }

    public static SFSessionHandler$States valueOf(String string) {
        return Enum.valueOf(SFSessionHandler$States.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSessionHandler$States() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFSessionHandler$States[] ikq() {
        return new SFSessionHandler$States[]{NO_SESSION, AWAITING_INVITATION_RESPONSE, SESSION_STARTED, AWAITING_END_RESPONSE, SESSION_STOPPED};
    }

    static {
        vsi = SFSessionHandler$States.ikq();
    }
}

