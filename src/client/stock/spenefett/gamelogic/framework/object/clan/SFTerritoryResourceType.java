// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan;

public final class SFTerritoryResourceType
extends Enum {
    public static final /* enum */ SFTerritoryResourceType LawlessVillage = new SFTerritoryResourceType("LawlessVillage", 0);
    public static final /* enum */ SFTerritoryResourceType SeaVillage = new SFTerritoryResourceType("SeaVillage", 1);
    private static final /* synthetic */ SFTerritoryResourceType[] lkv;

    public static SFTerritoryResourceType[] values() {
        return (SFTerritoryResourceType[])lkv.clone();
    }

    public static SFTerritoryResourceType valueOf(String string) {
        return Enum.valueOf(SFTerritoryResourceType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFTerritoryResourceType() {
        void var2_-1;
        void var1_-1;
    }

    public static SFTerritoryResourceType fromName(String string) {
        if (string == null) {
            return null;
        }
        for (SFTerritoryResourceType sFTerritoryResourceType : SFTerritoryResourceType.values()) {
            if (!sFTerritoryResourceType.name().equals(string)) continue;
            return sFTerritoryResourceType;
        }
        return null;
    }

    private static /* synthetic */ SFTerritoryResourceType[] ehh() {
        return new SFTerritoryResourceType[]{LawlessVillage, SeaVillage};
    }

    static {
        lkv = SFTerritoryResourceType.ehh();
    }
}

