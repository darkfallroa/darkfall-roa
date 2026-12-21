// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.SFTileRatingConstraint;

class bmf {
    static final /* synthetic */ int[] kvq;

    static {
        kvq = new int[SFTileRatingConstraint.values().length];
        try {
            bmf.kvq[SFTileRatingConstraint.None.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bmf.kvq[SFTileRatingConstraint.Lawful.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bmf.kvq[SFTileRatingConstraint.Lawless.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

