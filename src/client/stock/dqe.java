// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.city.SFCityServer$InvulnerableState;
import spenefett.gamelogic.framework.object.city.SFCityStructureActionType;

class dqe {
    static final /* synthetic */ int[] ytf;
    static final /* synthetic */ int[] ytg;

    static {
        ytg = new int[SFCityServer$InvulnerableState.values().length];
        try {
            dqe.ytg[SFCityServer$InvulnerableState.Invulnerable.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dqe.ytg[SFCityServer$InvulnerableState.Inactive.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dqe.ytg[SFCityServer$InvulnerableState.Active.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        ytf = new int[SFCityStructureActionType.values().length];
        try {
            dqe.ytf[SFCityStructureActionType.DISABLE_BUILDING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dqe.ytf[SFCityStructureActionType.DOWNGRADE_BUILDING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dqe.ytf[SFCityStructureActionType.DESTROY_BUILDING.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dqe.ytf[SFCityStructureActionType.NO_ACTION.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

