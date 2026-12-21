// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForConquest$ChallengePhase;
import spenefett.gui.darkfall.managers.SFManagerForConquest$ChallengeType;

class idz {
    static final /* synthetic */ int[] apuk;
    static final /* synthetic */ int[] apul;

    static {
        apul = new int[SFManagerForConquest$ChallengeType.values().length];
        try {
            idz.apul[SFManagerForConquest$ChallengeType.Attack.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            idz.apul[SFManagerForConquest$ChallengeType.Defence.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        apuk = new int[SFManagerForConquest$ChallengePhase.values().length];
        try {
            idz.apuk[SFManagerForConquest$ChallengePhase.PhaseOne.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            idz.apuk[SFManagerForConquest$ChallengePhase.SiegeStonePlacement.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            idz.apuk[SFManagerForConquest$ChallengePhase.PhaseTwo.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

