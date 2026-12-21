// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

public class SFSpecialEffectFlags {
    public static final int NO_VARIABLE = 0;
    public static final int HITSOUND_ENABLED = 1;
    public static final int PRIVATE_MESSAGE_SOUND_ENABLED = 2;

    public static final boolean isFlagEnabled(int n2) {
        switch (n2) {
            case 1: {
                return dpj.ash();
            }
            case 2: {
                return dpj.asi();
            }
        }
        return false;
    }
}

