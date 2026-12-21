// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol;

public final class SFExternalObjectInfo$States
extends Enum {
    public static final /* enum */ SFExternalObjectInfo$States STATE_ATTACHED = new SFExternalObjectInfo$States("STATE_ATTACHED", 0);
    public static final /* enum */ SFExternalObjectInfo$States STATE_DETACHED = new SFExternalObjectInfo$States("STATE_DETACHED", 1);
    public static final /* enum */ SFExternalObjectInfo$States STATE_PENDING_ATTACHING = new SFExternalObjectInfo$States("STATE_PENDING_ATTACHING", 2);
    public static final /* enum */ SFExternalObjectInfo$States STATE_PENDING_DETACHING = new SFExternalObjectInfo$States("STATE_PENDING_DETACHING", 3);
    public static final /* enum */ SFExternalObjectInfo$States STATE_PENDING_DETATCH_LOGOUT = new SFExternalObjectInfo$States("STATE_PENDING_DETATCH_LOGOUT", 4);
    private static final /* synthetic */ SFExternalObjectInfo$States[] dib;

    public static SFExternalObjectInfo$States[] values() {
        return (SFExternalObjectInfo$States[])dib.clone();
    }

    public static SFExternalObjectInfo$States valueOf(String string) {
        return Enum.valueOf(SFExternalObjectInfo$States.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFExternalObjectInfo$States() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFExternalObjectInfo$States[] asu() {
        return new SFExternalObjectInfo$States[]{STATE_ATTACHED, STATE_DETACHED, STATE_PENDING_ATTACHING, STATE_PENDING_DETACHING, STATE_PENDING_DETATCH_LOGOUT};
    }

    static {
        dib = SFExternalObjectInfo$States.asu();
    }
}

