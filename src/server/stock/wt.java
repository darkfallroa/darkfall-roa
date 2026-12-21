// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;

class wt {
    static final /* synthetic */ int[] Vy;

    static {
        Vy = new int[SFAITactic$SFAITacticType.values().length];
        try {
            wt.Vy[SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_LONG_RANGE_MAGIC.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            wt.Vy[SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_SHORT_RANGE_MAGIC.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            wt.Vy[SFAITactic$SFAITacticType.TACTIC_DEBUFF_RANGE_MAGIC.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            wt.Vy[SFAITactic$SFAITacticType.TACTIC_ANTITANK_MAGIC.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

