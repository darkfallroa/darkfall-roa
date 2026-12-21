// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.Filters$ChallengeFilters;

class cyn {
    static final /* synthetic */ int[] ckD;

    static {
        ckD = new int[Filters$ChallengeFilters.values().length];
        try {
            cyn.ckD[Filters$ChallengeFilters.Issued.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cyn.ckD[Filters$ChallengeFilters.Received.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

