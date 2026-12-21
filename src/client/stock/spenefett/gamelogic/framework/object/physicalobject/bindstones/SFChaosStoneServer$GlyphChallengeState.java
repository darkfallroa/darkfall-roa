// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.physicalobject.bindstones;

public final class SFChaosStoneServer$GlyphChallengeState
extends Enum {
    public static final /* enum */ SFChaosStoneServer$GlyphChallengeState IDLE = new SFChaosStoneServer$GlyphChallengeState("IDLE", 0);
    public static final /* enum */ SFChaosStoneServer$GlyphChallengeState CHALLENGED = new SFChaosStoneServer$GlyphChallengeState("CHALLENGED", 1);
    public static final /* enum */ SFChaosStoneServer$GlyphChallengeState IMMUNE = new SFChaosStoneServer$GlyphChallengeState("IMMUNE", 2);
    private static final /* synthetic */ SFChaosStoneServer$GlyphChallengeState[] cdjs;

    public static SFChaosStoneServer$GlyphChallengeState[] values() {
        return (SFChaosStoneServer$GlyphChallengeState[])cdjs.clone();
    }

    public static SFChaosStoneServer$GlyphChallengeState valueOf(String string) {
        return Enum.valueOf(SFChaosStoneServer$GlyphChallengeState.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFChaosStoneServer$GlyphChallengeState() {
        void var2_-1;
        void var1_-1;
    }

    public static SFChaosStoneServer$GlyphChallengeState fromOrdinal(int n) {
        if (n < 0 || n >= SFChaosStoneServer$GlyphChallengeState.values().length) {
            return IDLE;
        }
        return SFChaosStoneServer$GlyphChallengeState.values()[n];
    }

    private static /* synthetic */ SFChaosStoneServer$GlyphChallengeState[] uou() {
        return new SFChaosStoneServer$GlyphChallengeState[]{IDLE, CHALLENGED, IMMUNE};
    }

    static {
        cdjs = SFChaosStoneServer$GlyphChallengeState.uou();
    }
}

