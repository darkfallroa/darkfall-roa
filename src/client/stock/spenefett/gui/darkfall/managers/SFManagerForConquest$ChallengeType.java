// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.managers;

public final class SFManagerForConquest$ChallengeType
extends Enum {
    public static final /* enum */ SFManagerForConquest$ChallengeType Attack = new SFManagerForConquest$ChallengeType("Attack", 0);
    public static final /* enum */ SFManagerForConquest$ChallengeType Defence = new SFManagerForConquest$ChallengeType("Defence", 1);
    private static final /* synthetic */ SFManagerForConquest$ChallengeType[] auxt;

    public static SFManagerForConquest$ChallengeType[] values() {
        return (SFManagerForConquest$ChallengeType[])auxt.clone();
    }

    public static SFManagerForConquest$ChallengeType valueOf(String string) {
        return Enum.valueOf(SFManagerForConquest$ChallengeType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFManagerForConquest$ChallengeType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFManagerForConquest$ChallengeType[] ohh() {
        return new SFManagerForConquest$ChallengeType[]{Attack, Defence};
    }

    static {
        auxt = SFManagerForConquest$ChallengeType.ohh();
    }
}

