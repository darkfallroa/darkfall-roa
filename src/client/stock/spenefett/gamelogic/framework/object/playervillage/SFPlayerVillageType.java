// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.playervillage;

import spenefett.gamelogic.framework.object.clan.SFTerritoryResourceType;

public final class SFPlayerVillageType
extends Enum {
    public static final /* enum */ SFPlayerVillageType UNKNOWN_VILLAGE = new SFPlayerVillageType("UNKNOWN_VILLAGE", 0);
    public static final /* enum */ SFPlayerVillageType NORMAL_VILLAGE = new SFPlayerVillageType("NORMAL_VILLAGE", 1);
    public static final /* enum */ SFPlayerVillageType LAWLESS_VILLAGE = new SFPlayerVillageType("LAWLESS_VILLAGE", 2);
    public static final /* enum */ SFPlayerVillageType SEA_VILLAGE = new SFPlayerVillageType("SEA_VILLAGE", 3);
    public static SFPlayerVillageType[] Values;
    private static final /* synthetic */ SFPlayerVillageType[] tau;

    public static SFPlayerVillageType[] values() {
        return (SFPlayerVillageType[])tau.clone();
    }

    public static SFPlayerVillageType valueOf(String string) {
        return Enum.valueOf(SFPlayerVillageType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFPlayerVillageType() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return Values.length;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < SFPlayerVillageType.getValueCount();
    }

    public static final SFPlayerVillageType getValueByOrdinal(int n) {
        return Values[n];
    }

    public boolean usesDamageBasedCapture() {
        return this == LAWLESS_VILLAGE || this == SEA_VILLAGE;
    }

    public boolean usesControlPlatformCapture() {
        return this == NORMAL_VILLAGE || this == UNKNOWN_VILLAGE;
    }

    public boolean isBillboardTeleportBlocked() {
        return this == LAWLESS_VILLAGE || this == SEA_VILLAGE;
    }

    public SFTerritoryResourceType toTerritoryResourceType() {
        switch (this.ordinal()) {
            case 2: {
                return SFTerritoryResourceType.LawlessVillage;
            }
            case 3: {
                return SFTerritoryResourceType.SeaVillage;
            }
        }
        return null;
    }

    private static /* synthetic */ SFPlayerVillageType[] hyg() {
        return new SFPlayerVillageType[]{UNKNOWN_VILLAGE, NORMAL_VILLAGE, LAWLESS_VILLAGE, SEA_VILLAGE};
    }

    static {
        tau = SFPlayerVillageType.hyg();
        Values = (SFPlayerVillageType[])SFPlayerVillageType.class.getEnumConstants();
    }
}

