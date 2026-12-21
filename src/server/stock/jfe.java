// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator$MeshCreationPhases;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator$SFAINavMeshType;

class jfe {
    static final /* synthetic */ int[] jxL;
    static final /* synthetic */ int[] eCz;

    static {
        eCz = new int[SFAINavMeshGenerator$SFAINavMeshType.values().length];
        try {
            jfe.eCz[SFAINavMeshGenerator$SFAINavMeshType.NORMAL.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jfe.eCz[SFAINavMeshGenerator$SFAINavMeshType.QUADRUPED_NORMAL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jfe.eCz[SFAINavMeshGenerator$SFAINavMeshType.BIG.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jfe.eCz[SFAINavMeshGenerator$SFAINavMeshType.QUADRUPED_BIG.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jfe.eCz[SFAINavMeshGenerator$SFAINavMeshType.WATER_DWELLER.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jfe.eCz[SFAINavMeshGenerator$SFAINavMeshType.WILDLIFE.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jfe.eCz[SFAINavMeshGenerator$SFAINavMeshType.HUGE.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jfe.eCz[SFAINavMeshGenerator$SFAINavMeshType.QUADRUPED_HUGE.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jfe.eCz[SFAINavMeshGenerator$SFAINavMeshType.WATER_FLOATER.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jfe.eCz[SFAINavMeshGenerator$SFAINavMeshType.QUADRUPED_GIGANTIC.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jfe.eCz[SFAINavMeshGenerator$SFAINavMeshType.GIGANTIC.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jfe.eCz[SFAINavMeshGenerator$SFAINavMeshType.AIR.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jfe.eCz[SFAINavMeshGenerator$SFAINavMeshType.UNDERWATER.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        jxL = new int[SFAINavMeshGenerator$MeshCreationPhases.values().length];
        try {
            jfe.jxL[SFAINavMeshGenerator$MeshCreationPhases.WAITING_START.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jfe.jxL[SFAINavMeshGenerator$MeshCreationPhases.FINDING_HITPOINTS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jfe.jxL[SFAINavMeshGenerator$MeshCreationPhases.MERGING_HITPOINTS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jfe.jxL[SFAINavMeshGenerator$MeshCreationPhases.CHECKING_HEADROOM.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jfe.jxL[SFAINavMeshGenerator$MeshCreationPhases.FINDING_NEIGHBOURS.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jfe.jxL[SFAINavMeshGenerator$MeshCreationPhases.CONNECTING_HITS.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jfe.jxL[SFAINavMeshGenerator$MeshCreationPhases.COMPUTING_SPECIAL_HEIGHTMAP.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jfe.jxL[SFAINavMeshGenerator$MeshCreationPhases.CREATING_HEIGHTMAP_FILE.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jfe.jxL[SFAINavMeshGenerator$MeshCreationPhases.CREATING_RAW_GRID.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jfe.jxL[SFAINavMeshGenerator$MeshCreationPhases.DRAWING_MESH.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jfe.jxL[SFAINavMeshGenerator$MeshCreationPhases.WAITING_NAVMESH_GENERATION.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jfe.jxL[SFAINavMeshGenerator$MeshCreationPhases.CLEANING.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

