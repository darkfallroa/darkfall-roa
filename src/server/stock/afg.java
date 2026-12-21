// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIWildlife$FakeMoveState;

class afg {
    static final /* synthetic */ int[] aoX;

    static {
        aoX = new int[SFAIWildlife$FakeMoveState.values().length];
        try {
            afg.aoX[SFAIWildlife$FakeMoveState.IDLE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            afg.aoX[SFAIWildlife$FakeMoveState.AFRAID.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            afg.aoX[SFAIWildlife$FakeMoveState.NONE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            afg.aoX[SFAIWildlife$FakeMoveState.DEEP_IDLE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            afg.aoX[SFAIWildlife$FakeMoveState.ROAM.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            afg.aoX[SFAIWildlife$FakeMoveState.PANIC.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

