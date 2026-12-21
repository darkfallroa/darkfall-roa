// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.util;

public final class SFAINavMeshGenerator$MeshCreationPhases
extends Enum {
    public static final /* enum */ SFAINavMeshGenerator$MeshCreationPhases CHECKING_HEADROOM = new SFAINavMeshGenerator$MeshCreationPhases("CHECKING_HEADROOM", 0);
    public static final /* enum */ SFAINavMeshGenerator$MeshCreationPhases CLEANING = new SFAINavMeshGenerator$MeshCreationPhases("CLEANING", 1);
    public static final /* enum */ SFAINavMeshGenerator$MeshCreationPhases COMPUTING_SPECIAL_HEIGHTMAP = new SFAINavMeshGenerator$MeshCreationPhases("COMPUTING_SPECIAL_HEIGHTMAP", 2);
    public static final /* enum */ SFAINavMeshGenerator$MeshCreationPhases CONNECTING_HITS = new SFAINavMeshGenerator$MeshCreationPhases("CONNECTING_HITS", 3);
    public static final /* enum */ SFAINavMeshGenerator$MeshCreationPhases CREATING_HEIGHTMAP_FILE = new SFAINavMeshGenerator$MeshCreationPhases("CREATING_HEIGHTMAP_FILE", 4);
    public static final /* enum */ SFAINavMeshGenerator$MeshCreationPhases CREATING_RAW_GRID = new SFAINavMeshGenerator$MeshCreationPhases("CREATING_RAW_GRID", 5);
    public static final /* enum */ SFAINavMeshGenerator$MeshCreationPhases DRAWING_MESH = new SFAINavMeshGenerator$MeshCreationPhases("DRAWING_MESH", 6);
    public static final /* enum */ SFAINavMeshGenerator$MeshCreationPhases FINDING_HITPOINTS = new SFAINavMeshGenerator$MeshCreationPhases("FINDING_HITPOINTS", 7);
    public static final /* enum */ SFAINavMeshGenerator$MeshCreationPhases FINDING_NEIGHBOURS = new SFAINavMeshGenerator$MeshCreationPhases("FINDING_NEIGHBOURS", 8);
    public static final /* enum */ SFAINavMeshGenerator$MeshCreationPhases MERGING_HITPOINTS = new SFAINavMeshGenerator$MeshCreationPhases("MERGING_HITPOINTS", 9);
    public static final /* enum */ SFAINavMeshGenerator$MeshCreationPhases WAITING_NAVMESH_GENERATION = new SFAINavMeshGenerator$MeshCreationPhases("WAITING_NAVMESH_GENERATION", 10);
    public static final /* enum */ SFAINavMeshGenerator$MeshCreationPhases WAITING_START = new SFAINavMeshGenerator$MeshCreationPhases("WAITING_START", 11);
    private static final /* synthetic */ SFAINavMeshGenerator$MeshCreationPhases[] jfa;

    public static SFAINavMeshGenerator$MeshCreationPhases[] values() {
        return (SFAINavMeshGenerator$MeshCreationPhases[])jfa.clone();
    }

    public static SFAINavMeshGenerator$MeshCreationPhases valueOf(String string) {
        return Enum.valueOf(SFAINavMeshGenerator$MeshCreationPhases.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAINavMeshGenerator$MeshCreationPhases() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAINavMeshGenerator$MeshCreationPhases[] dns() {
        return new SFAINavMeshGenerator$MeshCreationPhases[]{CHECKING_HEADROOM, CLEANING, COMPUTING_SPECIAL_HEIGHTMAP, CONNECTING_HITS, CREATING_HEIGHTMAP_FILE, CREATING_RAW_GRID, DRAWING_MESH, FINDING_HITPOINTS, FINDING_NEIGHBOURS, MERGING_HITPOINTS, WAITING_NAVMESH_GENERATION, WAITING_START};
    }

    static {
        jfa = SFAINavMeshGenerator$MeshCreationPhases.dns();
    }
}

