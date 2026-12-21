// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.message.admin;

public final class SFAdminCityStructureOperationType
extends Enum {
    public static final /* enum */ SFAdminCityStructureOperationType BuildOrUpgrade = new SFAdminCityStructureOperationType("BuildOrUpgrade", 0);
    public static final /* enum */ SFAdminCityStructureOperationType RazeCity = new SFAdminCityStructureOperationType("RazeCity", 1);
    private static final SFAdminCityStructureOperationType[] afml;
    private static final /* synthetic */ SFAdminCityStructureOperationType[] afmm;

    public static SFAdminCityStructureOperationType[] values() {
        return (SFAdminCityStructureOperationType[])afmm.clone();
    }

    public static SFAdminCityStructureOperationType valueOf(String string) {
        return Enum.valueOf(SFAdminCityStructureOperationType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAdminCityStructureOperationType() {
        void var2_-1;
        void var1_-1;
    }

    public static SFAdminCityStructureOperationType fromOrdinal(int n) {
        if (n < 0 || n >= afml.length) {
            return null;
        }
        return afml[n];
    }

    private static /* synthetic */ SFAdminCityStructureOperationType[] kow() {
        return new SFAdminCityStructureOperationType[]{BuildOrUpgrade, RazeCity};
    }

    static {
        afmm = SFAdminCityStructureOperationType.kow();
        afml = (SFAdminCityStructureOperationType[])SFAdminCityStructureOperationType.class.getEnumConstants();
    }
}

