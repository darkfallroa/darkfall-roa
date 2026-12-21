// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants$AudioEffectTypes;

class ofr {
    static final /* synthetic */ int[] bxaz;

    static {
        bxaz = new int[SFSpecialEffectConstants$AudioEffectTypes.values().length];
        try {
            ofr.bxaz[SFSpecialEffectConstants$AudioEffectTypes.SINGLE_AUDIO.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ofr.bxaz[SFSpecialEffectConstants$AudioEffectTypes.RANDOM_SINGLE_AUDIO.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ofr.bxaz[SFSpecialEffectConstants$AudioEffectTypes.RANDOM_SINGLE_CHANCE_AUDIO.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

