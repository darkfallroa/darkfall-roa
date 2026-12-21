// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo$TileRating;

public class adf {
    public static final /* synthetic */ int[] aml;

    static {
        aml = new int[SFGamelogicInfo$TileRating.values().length];
        try {
            adf.aml[SFGamelogicInfo$TileRating.LAWFUL_PLAYER_CITY.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            adf.aml[SFGamelogicInfo$TileRating.LAWLESS_PLAYER_CITY.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

