// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator$SFAINavMeshType;
import spenefett.util.SFGameTime$DayPeriods;

public class bfs {
    public static final /* synthetic */ int[] jan;
    public static final /* synthetic */ int[] jao;

    static {
        jao = new int[SFAINavMeshGenerator$SFAINavMeshType.values().length];
        try {
            bfs.jao[SFAINavMeshGenerator$SFAINavMeshType.UNDERWATER.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bfs.jao[SFAINavMeshGenerator$SFAINavMeshType.WATER_FLOATER.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bfs.jao[SFAINavMeshGenerator$SFAINavMeshType.AIR.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bfs.jao[SFAINavMeshGenerator$SFAINavMeshType.WATER_DWELLER.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bfs.jao[SFAINavMeshGenerator$SFAINavMeshType.QUADRUPED_BIG.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bfs.jao[SFAINavMeshGenerator$SFAINavMeshType.BIG.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bfs.jao[SFAINavMeshGenerator$SFAINavMeshType.HUGE.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bfs.jao[SFAINavMeshGenerator$SFAINavMeshType.QUADRUPED_HUGE.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bfs.jao[SFAINavMeshGenerator$SFAINavMeshType.NORMAL.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bfs.jao[SFAINavMeshGenerator$SFAINavMeshType.QUADRUPED_NORMAL.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bfs.jao[SFAINavMeshGenerator$SFAINavMeshType.GIGANTIC.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bfs.jao[SFAINavMeshGenerator$SFAINavMeshType.QUADRUPED_GIGANTIC.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        jan = new int[SFGameTime$DayPeriods.values().length];
        try {
            bfs.jan[SFGameTime$DayPeriods.MORNING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bfs.jan[SFGameTime$DayPeriods.DAY.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bfs.jan[SFGameTime$DayPeriods.EVENING.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bfs.jan[SFGameTime$DayPeriods.NIGHT.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

