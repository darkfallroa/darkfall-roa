// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.internalmessage.SFAIInternalMessage$SFAIInternalMessageTypes;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint$NavMeshState;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint$SFAISpawnSensor;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint$SFAISpawnTimer;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget$SFAITargetType;

class ewi {
    static final /* synthetic */ int[] fEI;
    static final /* synthetic */ int[] fEJ;
    static final /* synthetic */ int[] fEK;
    static final /* synthetic */ int[] fEL;
    static final /* synthetic */ int[] fEM;

    static {
        fEM = new int[SFAIInternalMessage$SFAIInternalMessageTypes.values().length];
        try {
            ewi.fEM[SFAIInternalMessage$SFAIInternalMessageTypes.CREATE_GRAPHPATH.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        fEL = new int[SFAIMonsterTarget$SFAITargetType.values().length];
        try {
            ewi.fEL[SFAIMonsterTarget$SFAITargetType.MONSTER.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ewi.fEL[SFAIMonsterTarget$SFAITargetType.SPAWN.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        fEK = new int[SFAISpawnpoint$SFAISpawnTimer.values().length];
        try {
            ewi.fEK[SFAISpawnpoint$SFAISpawnTimer.UPDATE_SPAWN.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ewi.fEK[SFAISpawnpoint$SFAISpawnTimer.GLOBAL_SPECIAL_DELAY.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        fEJ = new int[SFAISpawnpoint$SFAISpawnSensor.values().length];
        try {
            ewi.fEJ[SFAISpawnpoint$SFAISpawnSensor.REGISTERED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ewi.fEJ[SFAISpawnpoint$SFAISpawnSensor.UNREGISTERED.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ewi.fEJ[SFAISpawnpoint$SFAISpawnSensor.WAITING_REG.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ewi.fEJ[SFAISpawnpoint$SFAISpawnSensor.WAITING_UNREG.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        fEI = new int[SFAISpawnpoint$NavMeshState.values().length];
        try {
            ewi.fEI[SFAISpawnpoint$NavMeshState.AWAITING_CREATION.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ewi.fEI[SFAISpawnpoint$NavMeshState.LOADING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ewi.fEI[SFAISpawnpoint$NavMeshState.UNLOADED.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ewi.fEI[SFAISpawnpoint$NavMeshState.MISSING.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ewi.fEI[SFAISpawnpoint$NavMeshState.LOADED.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ewi.fEI[SFAISpawnpoint$NavMeshState.LOCK_AND_LOAD.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ewi.fEI[SFAISpawnpoint$NavMeshState.NOT_AVAILABLE.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ewi.fEI[SFAISpawnpoint$NavMeshState.REQUEST_LOAD.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

