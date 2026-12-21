// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerAttackInfo$ValidTargets;

class rlx {
    static final /* synthetic */ int[] cnyq;

    static {
        cnyq = new int[SFAIGuardTowerAttackInfo$ValidTargets.values().length];
        try {
            rlx.cnyq[SFAIGuardTowerAttackInfo$ValidTargets.ANY.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            rlx.cnyq[SFAIGuardTowerAttackInfo$ValidTargets.LAWFUL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            rlx.cnyq[SFAIGuardTowerAttackInfo$ValidTargets.LAWLESS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

