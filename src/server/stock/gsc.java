// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.city.SFCityBuildingOperationType;

class gsc {
    static final /* synthetic */ int[] hCC;

    static {
        hCC = new int[SFCityBuildingOperationType.values().length];
        try {
            gsc.hCC[SFCityBuildingOperationType.Build.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gsc.hCC[SFCityBuildingOperationType.Upgrade.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gsc.hCC[SFCityBuildingOperationType.Downgrade.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gsc.hCC[SFCityBuildingOperationType.Destroy.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

