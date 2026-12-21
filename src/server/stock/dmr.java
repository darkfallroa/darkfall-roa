// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.missile.SFNaturalMissileInfo$NaturalMissileTypes;

class dmr {
    static final /* synthetic */ int[] ewf;

    static {
        ewf = new int[SFNaturalMissileInfo$NaturalMissileTypes.values().length];
        try {
            dmr.ewf[SFNaturalMissileInfo$NaturalMissileTypes.AREA_MODIFICATION_DURATION.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dmr.ewf[SFNaturalMissileInfo$NaturalMissileTypes.AREA_MODIFICATION_INSTANT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dmr.ewf[SFNaturalMissileInfo$NaturalMissileTypes.MODIFICATION_DURATION.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dmr.ewf[SFNaturalMissileInfo$NaturalMissileTypes.MODIFICATION_INSTANT.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

