// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan;

public final class SFClanActivitySchedule$State
extends Enum {
    public static final /* enum */ SFClanActivitySchedule$State ACTIVE = new SFClanActivitySchedule$State("ACTIVE", 0);
    public static final /* enum */ SFClanActivitySchedule$State PROTECTED = new SFClanActivitySchedule$State("PROTECTED", 1);
    public static final /* enum */ SFClanActivitySchedule$State INACTIVE = new SFClanActivitySchedule$State("INACTIVE", 2);
    private static final /* synthetic */ SFClanActivitySchedule$State[] cmws;

    public static SFClanActivitySchedule$State[] values() {
        return (SFClanActivitySchedule$State[])cmws.clone();
    }

    public static SFClanActivitySchedule$State valueOf(String string) {
        return Enum.valueOf(SFClanActivitySchedule$State.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFClanActivitySchedule$State() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFClanActivitySchedule$State[] wsk() {
        return new SFClanActivitySchedule$State[]{ACTIVE, PROTECTED, INACTIVE};
    }

    static {
        cmws = SFClanActivitySchedule$State.wsk();
    }
}

