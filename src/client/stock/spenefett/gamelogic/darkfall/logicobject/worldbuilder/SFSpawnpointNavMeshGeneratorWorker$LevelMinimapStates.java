// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.darkfall.logicobject.worldbuilder;

final class SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates
extends Enum {
    public static final /* enum */ SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates DONE = new SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates("DONE", 0);
    public static final /* enum */ SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates GENERATE_GRAPH = new SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates("GENERATE_GRAPH", 1);
    public static final /* enum */ SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates GENERATING_GRAPH = new SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates("GENERATING_GRAPH", 2);
    public static final /* enum */ SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates GET_SPAWNPOINTS = new SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates("GET_SPAWNPOINTS", 3);
    public static final /* enum */ SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates LEVEL_LOADED = new SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates("LEVEL_LOADED", 4);
    public static final /* enum */ SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates LOAD_LEVEL = new SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates("LOAD_LEVEL", 5);
    public static final /* enum */ SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates LOADING_LEVEL = new SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates("LOADING_LEVEL", 6);
    public static final /* enum */ SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates MOVE_CAMERA = new SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates("MOVE_CAMERA", 7);
    public static final /* enum */ SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates READY = new SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates("READY", 8);
    public static final /* enum */ SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates START = new SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates("START", 9);
    public static final /* enum */ SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates UNLOAD_PREVIOUS_LEVEL = new SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates("UNLOAD_PREVIOUS_LEVEL", 10);
    public static final /* enum */ SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates UNLOADING_PREVIOUS_LEVEL = new SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates("UNLOADING_PREVIOUS_LEVEL", 11);
    private static final /* synthetic */ SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates[] azr;

    public static SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates[] values() {
        return (SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates[])azr.clone();
    }

    public static SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates valueOf(String string) {
        return Enum.valueOf(SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates[] ajl() {
        return new SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates[]{DONE, GENERATE_GRAPH, GENERATING_GRAPH, GET_SPAWNPOINTS, LEVEL_LOADED, LOAD_LEVEL, LOADING_LEVEL, MOVE_CAMERA, READY, START, UNLOAD_PREVIOUS_LEVEL, UNLOADING_PREVIOUS_LEVEL};
    }

    static {
        azr = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.ajl();
    }
}

