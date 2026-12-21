// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.managers;

public final class SFManagerForConquest$ChallengePhase
extends Enum {
    public static final /* enum */ SFManagerForConquest$ChallengePhase SiegeStonePlacement = new SFManagerForConquest$ChallengePhase("SiegeStonePlacement", 0);
    public static final /* enum */ SFManagerForConquest$ChallengePhase PhaseOne = new SFManagerForConquest$ChallengePhase("PhaseOne", 1);
    public static final /* enum */ SFManagerForConquest$ChallengePhase PhaseTwo = new SFManagerForConquest$ChallengePhase("PhaseTwo", 2);
    private static final /* synthetic */ SFManagerForConquest$ChallengePhase[] auxs;

    public static SFManagerForConquest$ChallengePhase[] values() {
        return (SFManagerForConquest$ChallengePhase[])auxs.clone();
    }

    public static SFManagerForConquest$ChallengePhase valueOf(String string) {
        return Enum.valueOf(SFManagerForConquest$ChallengePhase.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFManagerForConquest$ChallengePhase() {
        void var2_-1;
        void var1_-1;
    }

    public String getDisplayName() {
        switch (this.ordinal()) {
            case 0: {
                return "Siege-Stone Placement";
            }
            case 1: {
                return "Count-Down Phase";
            }
            case 2: {
                return "Fighting Has Begun!";
            }
        }
        return "???";
    }

    private static /* synthetic */ SFManagerForConquest$ChallengePhase[] ohg() {
        return new SFManagerForConquest$ChallengePhase[]{SiegeStonePlacement, PhaseOne, PhaseTwo};
    }

    static {
        auxs = SFManagerForConquest$ChallengePhase.ohg();
    }
}

