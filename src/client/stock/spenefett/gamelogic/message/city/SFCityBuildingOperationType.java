// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.message.city;

public final class SFCityBuildingOperationType
extends Enum {
    public static final /* enum */ SFCityBuildingOperationType View = new SFCityBuildingOperationType("View", 0);
    public static final /* enum */ SFCityBuildingOperationType Build = new SFCityBuildingOperationType("Build", 1);
    public static final /* enum */ SFCityBuildingOperationType Upgrade = new SFCityBuildingOperationType("Upgrade", 2);
    public static final /* enum */ SFCityBuildingOperationType Downgrade = new SFCityBuildingOperationType("Downgrade", 3);
    public static final /* enum */ SFCityBuildingOperationType Destroy = new SFCityBuildingOperationType("Destroy", 4);
    public static final /* enum */ SFCityBuildingOperationType MaintenanceHamlet = new SFCityBuildingOperationType("MaintenanceHamlet", 5);
    public static final /* enum */ SFCityBuildingOperationType MaintenanceCity = new SFCityBuildingOperationType("MaintenanceCity", 6);
    private static final /* synthetic */ SFCityBuildingOperationType[] agfe;

    public static SFCityBuildingOperationType[] values() {
        return (SFCityBuildingOperationType[])agfe.clone();
    }

    public static SFCityBuildingOperationType valueOf(String string) {
        return Enum.valueOf(SFCityBuildingOperationType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFCityBuildingOperationType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFCityBuildingOperationType[] ksp() {
        return new SFCityBuildingOperationType[]{View, Build, Upgrade, Downgrade, Destroy, MaintenanceHamlet, MaintenanceCity};
    }

    static {
        agfe = SFCityBuildingOperationType.ksp();
    }
}

