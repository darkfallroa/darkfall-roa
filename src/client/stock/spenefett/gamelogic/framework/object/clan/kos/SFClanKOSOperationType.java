// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan.kos;

public final class SFClanKOSOperationType
extends Enum {
    public static final /* enum */ SFClanKOSOperationType GetKosList = new SFClanKOSOperationType("GetKosList", 0);
    public static final /* enum */ SFClanKOSOperationType AddPlayer = new SFClanKOSOperationType("AddPlayer", 1);
    public static final /* enum */ SFClanKOSOperationType RemovePlayer = new SFClanKOSOperationType("RemovePlayer", 2);
    public static final /* enum */ SFClanKOSOperationType GetGuardOperationPolicy = new SFClanKOSOperationType("GetGuardOperationPolicy", 3);
    public static final /* enum */ SFClanKOSOperationType ChangeGuardOperationPolicy = new SFClanKOSOperationType("ChangeGuardOperationPolicy", 4);
    private static SFClanKOSOperationType[] mau;
    private static final /* synthetic */ SFClanKOSOperationType[] mav;

    public static SFClanKOSOperationType[] values() {
        return (SFClanKOSOperationType[])mav.clone();
    }

    public static SFClanKOSOperationType valueOf(String string) {
        return Enum.valueOf(SFClanKOSOperationType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFClanKOSOperationType() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return mau.length;
    }

    public static final SFClanKOSOperationType getValueByOrdinal(int n) {
        return mau[n];
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < SFClanKOSOperationType.getValueCount();
    }

    public String getOperationName() {
        switch (this.ordinal()) {
            case 1: {
                return "Add_Player";
            }
            case 2: {
                return "Remove_Player";
            }
            case 4: {
                return "ChangeGuardPolicy";
            }
            case 3: {
                return "GetGuardPolicy";
            }
            case 0: {
                return "Kill_On_Sight_List";
            }
        }
        return "Unknown_Operation";
    }

    private static /* synthetic */ SFClanKOSOperationType[] erm() {
        return new SFClanKOSOperationType[]{GetKosList, AddPlayer, RemovePlayer, GetGuardOperationPolicy, ChangeGuardOperationPolicy};
    }

    static {
        mav = SFClanKOSOperationType.erm();
        mau = (SFClanKOSOperationType[])SFClanKOSOperationType.class.getEnumConstants();
    }
}

