// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.objectspace.SFEngineRelation$States;

class dxd {
    static final /* synthetic */ int[] aafh;

    static {
        aafh = new int[SFEngineRelation$States.values().length];
        try {
            dxd.aafh[SFEngineRelation$States.AWAITING_CREATION.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxd.aafh[SFEngineRelation$States.AWAITING_CREATION_RESPONSE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxd.aafh[SFEngineRelation$States.FAILED_TO_BE_CREATED.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxd.aafh[SFEngineRelation$States.CREATED.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxd.aafh[SFEngineRelation$States.REMOVED.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

