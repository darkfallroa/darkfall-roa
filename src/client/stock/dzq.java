// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.Filters$ChallengeStatusFilters;

class dzq {
    static final /* synthetic */ int[] aarz;

    static {
        aarz = new int[Filters$ChallengeStatusFilters.values().length];
        try {
            dzq.aarz[Filters$ChallengeStatusFilters.Won.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dzq.aarz[Filters$ChallengeStatusFilters.Lost.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dzq.aarz[Filters$ChallengeStatusFilters.TimeOut.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dzq.aarz[Filters$ChallengeStatusFilters.PeaceTreaty.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dzq.aarz[Filters$ChallengeStatusFilters.Active.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

