// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.city.SFCityBuildingOperationType;

class chg {
    static final /* synthetic */ int[] pcg;

    static {
        pcg = new int[SFCityBuildingOperationType.values().length];
        try {
            chg.pcg[SFCityBuildingOperationType.Build.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            chg.pcg[SFCityBuildingOperationType.Upgrade.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            chg.pcg[SFCityBuildingOperationType.Downgrade.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            chg.pcg[SFCityBuildingOperationType.Destroy.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            chg.pcg[SFCityBuildingOperationType.MaintenanceHamlet.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            chg.pcg[SFCityBuildingOperationType.MaintenanceCity.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

