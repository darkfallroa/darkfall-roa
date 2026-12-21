// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants$AudioEffectTypes;

class ipc {
    static final /* synthetic */ int[] jbd;

    static {
        jbd = new int[SFSpecialEffectConstants$AudioEffectTypes.values().length];
        try {
            ipc.jbd[SFSpecialEffectConstants$AudioEffectTypes.SINGLE_AUDIO.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ipc.jbd[SFSpecialEffectConstants$AudioEffectTypes.RANDOM_SINGLE_AUDIO.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ipc.jbd[SFSpecialEffectConstants$AudioEffectTypes.RANDOM_SINGLE_CHANCE_AUDIO.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

