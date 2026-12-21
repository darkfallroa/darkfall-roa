// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.city.SFCityStructureActionType;

class ajx {
    static final /* synthetic */ int[] aDG;

    static {
        aDG = new int[SFCityStructureActionType.values().length];
        try {
            ajx.aDG[SFCityStructureActionType.DISABLE_BUILDING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ajx.aDG[SFCityStructureActionType.DOWNGRADE_BUILDING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ajx.aDG[SFCityStructureActionType.DESTROY_BUILDING.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ajx.aDG[SFCityStructureActionType.NO_ACTION.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

