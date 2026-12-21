// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.duel;

final class SFDuelClient$PendingUpdateType
extends Enum {
    public static final /* enum */ SFDuelClient$PendingUpdateType ADD = new SFDuelClient$PendingUpdateType("ADD", 0);
    public static final /* enum */ SFDuelClient$PendingUpdateType UPDATE = new SFDuelClient$PendingUpdateType("UPDATE", 1);
    public static final /* enum */ SFDuelClient$PendingUpdateType REMOVE = new SFDuelClient$PendingUpdateType("REMOVE", 2);
    private static final /* synthetic */ SFDuelClient$PendingUpdateType[] miv;

    public static SFDuelClient$PendingUpdateType[] values() {
        return (SFDuelClient$PendingUpdateType[])miv.clone();
    }

    public static SFDuelClient$PendingUpdateType valueOf(String string) {
        return Enum.valueOf(SFDuelClient$PendingUpdateType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFDuelClient$PendingUpdateType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFDuelClient$PendingUpdateType[] eus() {
        return new SFDuelClient$PendingUpdateType[]{ADD, UPDATE, REMOVE};
    }

    static {
        miv = SFDuelClient$PendingUpdateType.eus();
    }
}

