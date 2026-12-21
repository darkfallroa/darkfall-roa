// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForConquest$ChallengePhase;
import spenefett.gui.darkfall.managers.SFManagerForConquest$ChallengeType;

class ieg {
    static final /* synthetic */ int[] apvn;
    static final /* synthetic */ int[] apvo;

    static {
        apvo = new int[SFManagerForConquest$ChallengeType.values().length];
        try {
            ieg.apvo[SFManagerForConquest$ChallengeType.Attack.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ieg.apvo[SFManagerForConquest$ChallengeType.Defence.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        apvn = new int[SFManagerForConquest$ChallengePhase.values().length];
        try {
            ieg.apvn[SFManagerForConquest$ChallengePhase.PhaseOne.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ieg.apvn[SFManagerForConquest$ChallengePhase.PhaseTwo.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ieg.apvn[SFManagerForConquest$ChallengePhase.SiegeStonePlacement.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

