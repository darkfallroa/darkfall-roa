// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer$LimboStates;

class kby {
    static final /* synthetic */ int[] jYY;

    static {
        jYY = new int[SFSessionObjectPlayer$LimboStates.values().length];
        try {
            kby.jYY[SFSessionObjectPlayer$LimboStates.INITIAL_SPAWN.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kby.jYY[SFSessionObjectPlayer$LimboStates.PLAYING_MONSTER.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kby.jYY[SFSessionObjectPlayer$LimboStates.RESPAWNING.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kby.jYY[SFSessionObjectPlayer$LimboStates.TELEPORTING.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kby.jYY[SFSessionObjectPlayer$LimboStates.PLAYING_MONSTER_NO_MORE.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

