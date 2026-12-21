// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawntile$NavMeshState;

class ckw {
    static final /* synthetic */ int[] dId;

    static {
        dId = new int[SFAISpawntile$NavMeshState.values().length];
        try {
            ckw.dId[SFAISpawntile$NavMeshState.INIT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ckw.dId[SFAISpawntile$NavMeshState.NOT_AVAILABLE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ckw.dId[SFAISpawntile$NavMeshState.REQUEST_LOAD.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ckw.dId[SFAISpawntile$NavMeshState.REQUEST_INIT_POS.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ckw.dId[SFAISpawntile$NavMeshState.READY.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

