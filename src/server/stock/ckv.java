// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.manager.SFAILocalTargetManagerComplex$SFAIVisibilityLines;

class ckv {
    static final /* synthetic */ int[] dIc;

    static {
        dIc = new int[SFAILocalTargetManagerComplex$SFAIVisibilityLines.values().length];
        try {
            ckv.dIc[SFAILocalTargetManagerComplex$SFAIVisibilityLines.EYE_TO_EYE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ckv.dIc[SFAILocalTargetManagerComplex$SFAIVisibilityLines.EYE_TO_PELVIS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ckv.dIc[SFAILocalTargetManagerComplex$SFAIVisibilityLines.EYE_TO_LEG.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

