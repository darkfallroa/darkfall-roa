// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;

class bek {
    static final /* synthetic */ int[] irx;

    static {
        irx = new int[SFAITactic$SFAITacticType.values().length];
        try {
            bek.irx[SFAITactic$SFAITacticType.TACTIC_HITANDRUN_RANGE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bek.irx[SFAITactic$SFAITacticType.TACTIC_HITANDRUN_MAGIC.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

