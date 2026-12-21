// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.Filters$ChallengeFilters;

class ecu {
    static final /* synthetic */ int[] abqn;

    static {
        abqn = new int[Filters$ChallengeFilters.values().length];
        try {
            ecu.abqn[Filters$ChallengeFilters.Received.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ecu.abqn[Filters$ChallengeFilters.Issued.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

