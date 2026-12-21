// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.warpgate.clan;

public final class SFWarpGateClanManager$ClanRequestType
extends Enum {
    public static final /* enum */ SFWarpGateClanManager$ClanRequestType Nothing = new SFWarpGateClanManager$ClanRequestType("Nothing", 0);
    public static final /* enum */ SFWarpGateClanManager$ClanRequestType BrowseClan = new SFWarpGateClanManager$ClanRequestType("BrowseClan", 1);
    public static final /* enum */ SFWarpGateClanManager$ClanRequestType ClanRelation = new SFWarpGateClanManager$ClanRequestType("ClanRelation", 2);
    public static final /* enum */ SFWarpGateClanManager$ClanRequestType ClanConfiguration = new SFWarpGateClanManager$ClanRequestType("ClanConfiguration", 3);
    public static final /* enum */ SFWarpGateClanManager$ClanRequestType ClanVault = new SFWarpGateClanManager$ClanRequestType("ClanVault", 4);
    public static final /* enum */ SFWarpGateClanManager$ClanRequestType OwnClanMotto = new SFWarpGateClanManager$ClanRequestType("OwnClanMotto", 5);
    private static final /* synthetic */ SFWarpGateClanManager$ClanRequestType[] abbt;

    public static SFWarpGateClanManager$ClanRequestType[] values() {
        return (SFWarpGateClanManager$ClanRequestType[])abbt.clone();
    }

    public static SFWarpGateClanManager$ClanRequestType valueOf(String string) {
        return Enum.valueOf(SFWarpGateClanManager$ClanRequestType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFWarpGateClanManager$ClanRequestType() {
        void var2_-1;
        void var1_-1;
    }

    public static SFWarpGateClanManager$ClanRequestType getType(int n) {
        if (n < 0 || n > SFWarpGateClanManager$ClanRequestType.values().length - 1) {
            return Nothing;
        }
        return SFWarpGateClanManager$ClanRequestType.values()[n];
    }

    private static /* synthetic */ SFWarpGateClanManager$ClanRequestType[] kjg() {
        return new SFWarpGateClanManager$ClanRequestType[]{Nothing, BrowseClan, ClanRelation, ClanConfiguration, ClanVault, OwnClanMotto};
    }

    static {
        abbt = SFWarpGateClanManager$ClanRequestType.kjg();
    }
}

