// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.duel;

public final class SFDuelMemberStatus
extends Enum {
    public static final /* enum */ SFDuelMemberStatus NONE = new SFDuelMemberStatus("NONE", 0);
    public static final /* enum */ SFDuelMemberStatus NOT_READY = new SFDuelMemberStatus("NOT_READY", 1);
    public static final /* enum */ SFDuelMemberStatus READY = new SFDuelMemberStatus("READY", 2);
    public static final /* enum */ SFDuelMemberStatus FIGHTING = new SFDuelMemberStatus("FIGHTING", 3);
    public static final /* enum */ SFDuelMemberStatus KNOCKED_OUT = new SFDuelMemberStatus("KNOCKED_OUT", 4);
    private static final /* synthetic */ SFDuelMemberStatus[] mjh;

    public static SFDuelMemberStatus[] values() {
        return (SFDuelMemberStatus[])mjh.clone();
    }

    public static SFDuelMemberStatus valueOf(String string) {
        return Enum.valueOf(SFDuelMemberStatus.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFDuelMemberStatus() {
        void var2_-1;
        void var1_-1;
    }

    public static SFDuelMemberStatus fromOrdinal(int n) {
        if (n < 0) {
            return NONE;
        }
        if (n >= SFDuelMemberStatus.values().length) {
            n = SFDuelMemberStatus.values().length - 1;
        }
        return SFDuelMemberStatus.values()[n];
    }

    private static /* synthetic */ SFDuelMemberStatus[] evc() {
        return new SFDuelMemberStatus[]{NONE, NOT_READY, READY, FIGHTING, KNOCKED_OUT};
    }

    static {
        mjh = SFDuelMemberStatus.evc();
    }
}

