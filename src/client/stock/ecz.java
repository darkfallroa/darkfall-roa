// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.Filters$ChallengeFilters;

class ecz {
    static final /* synthetic */ int[] abrn;

    static {
        abrn = new int[Filters$ChallengeFilters.values().length];
        try {
            ecz.abrn[Filters$ChallengeFilters.Issued.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ecz.abrn[Filters$ChallengeFilters.Received.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

