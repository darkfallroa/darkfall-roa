// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan.kos;

public enum SFClanKOSOperationType {
    GetKosList,
    AddPlayer,
    RemovePlayer,
    GetGuardOperationPolicy,
    ChangeGuardOperationPolicy;

    private static SFClanKOSOperationType[] lzo;

    public static final int getValueCount() {
        return lzo.length;
    }

    public static final SFClanKOSOperationType getValueByOrdinal(int n2) {
        return lzo[n2];
    }

    public static boolean isValidOrdinal(int n2) {
        return n2 >= 0 && n2 < SFClanKOSOperationType.getValueCount();
    }

    public String getOperationName() {
        switch (this) {
            case AddPlayer: {
                return "Add_Player";
            }
            case RemovePlayer: {
                return "Remove_Player";
            }
            case ChangeGuardOperationPolicy: {
                return "ChangeGuardPolicy";
            }
            case GetGuardOperationPolicy: {
                return "GetGuardPolicy";
            }
            case GetKosList: {
                return "Kill_On_Sight_List";
            }
        }
        return "Unknown_Operation";
    }

    static {
        lzo = (SFClanKOSOperationType[])SFClanKOSOperationType.class.getEnumConstants();
    }
}

