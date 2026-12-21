// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.Filters$ChallengeFilters;

class kcs {
    static final /* synthetic */ int[] ckD;

    static {
        ckD = new int[Filters$ChallengeFilters.values().length];
        try {
            kcs.ckD[Filters$ChallengeFilters.Received.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kcs.ckD[Filters$ChallengeFilters.Issued.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

