// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.Filters$ChallengeStatusFilters;

class knz {
    static final /* synthetic */ int[] gRu;

    static {
        gRu = new int[Filters$ChallengeStatusFilters.values().length];
        try {
            knz.gRu[Filters$ChallengeStatusFilters.Won.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            knz.gRu[Filters$ChallengeStatusFilters.Lost.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            knz.gRu[Filters$ChallengeStatusFilters.TimeOut.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            knz.gRu[Filters$ChallengeStatusFilters.PeaceTreaty.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            knz.gRu[Filters$ChallengeStatusFilters.Active.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

