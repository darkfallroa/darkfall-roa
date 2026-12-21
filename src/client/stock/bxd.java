// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo$TileRating;

class bxd {
    static final /* synthetic */ int[] noh;

    static {
        noh = new int[SFGamelogicInfo$TileRating.values().length];
        try {
            bxd.noh[SFGamelogicInfo$TileRating.CAPITAL_NPC.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bxd.noh[SFGamelogicInfo$TileRating.LAWFUL_NPC.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bxd.noh[SFGamelogicInfo$TileRating.LAWLESS_DUNGEON.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bxd.noh[SFGamelogicInfo$TileRating.LAWFUL_DUNGEON.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

