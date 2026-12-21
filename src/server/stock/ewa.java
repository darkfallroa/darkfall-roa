// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.util.SFTilePropertyFinder$TestingStates;

class ewa {
    static final /* synthetic */ int[] fDM;

    static {
        fDM = new int[SFTilePropertyFinder$TestingStates.values().length];
        try {
            ewa.fDM[SFTilePropertyFinder$TestingStates.IDLE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ewa.fDM[SFTilePropertyFinder$TestingStates.LOADING_TILE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ewa.fDM[SFTilePropertyFinder$TestingStates.TILE_LOADED.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ewa.fDM[SFTilePropertyFinder$TestingStates.SENT_RAYS.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ewa.fDM[SFTilePropertyFinder$TestingStates.TEST_COMPLETE.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

