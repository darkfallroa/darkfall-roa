// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants$SFAIMonsterFOV;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants$SFAIVisionType;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator$SFAINavMeshType;
import spenefett.util.SFGameTime$DayPeriods;

public class dry {
    public static final /* synthetic */ int[] eCw;
    public static final /* synthetic */ int[] eCx;
    public static final /* synthetic */ int[] eCy;
    static final /* synthetic */ int[] eCz;

    static {
        eCz = new int[SFAINavMeshGenerator$SFAINavMeshType.values().length];
        try {
            dry.eCz[SFAINavMeshGenerator$SFAINavMeshType.UNDERWATER.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dry.eCz[SFAINavMeshGenerator$SFAINavMeshType.WATER_FLOATER.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dry.eCz[SFAINavMeshGenerator$SFAINavMeshType.AIR.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dry.eCz[SFAINavMeshGenerator$SFAINavMeshType.WATER_DWELLER.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dry.eCz[SFAINavMeshGenerator$SFAINavMeshType.QUADRUPED_BIG.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dry.eCz[SFAINavMeshGenerator$SFAINavMeshType.BIG.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dry.eCz[SFAINavMeshGenerator$SFAINavMeshType.HUGE.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dry.eCz[SFAINavMeshGenerator$SFAINavMeshType.QUADRUPED_HUGE.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dry.eCz[SFAINavMeshGenerator$SFAINavMeshType.NORMAL.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dry.eCz[SFAINavMeshGenerator$SFAINavMeshType.QUADRUPED_NORMAL.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dry.eCz[SFAINavMeshGenerator$SFAINavMeshType.GIGANTIC.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dry.eCz[SFAINavMeshGenerator$SFAINavMeshType.QUADRUPED_GIGANTIC.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        eCy = new int[SFAIConstants$SFAIMonsterFOV.values().length];
        try {
            dry.eCy[SFAIConstants$SFAIMonsterFOV.FOV180.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dry.eCy[SFAIConstants$SFAIMonsterFOV.FOV270.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dry.eCy[SFAIConstants$SFAIMonsterFOV.FOV360.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dry.eCy[SFAIConstants$SFAIMonsterFOV.FOV90.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dry.eCy[SFAIConstants$SFAIMonsterFOV.FOV0.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        eCx = new int[SFAIConstants$SFAIVisionType.values().length];
        try {
            dry.eCx[SFAIConstants$SFAIVisionType.MAGICVISION.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dry.eCx[SFAIConstants$SFAIVisionType.DEFAULT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dry.eCx[SFAIConstants$SFAIVisionType.NOCTURNAL.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dry.eCx[SFAIConstants$SFAIVisionType.LOW_LIGHT.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        eCw = new int[SFGameTime$DayPeriods.values().length];
        try {
            dry.eCw[SFGameTime$DayPeriods.MORNING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dry.eCw[SFGameTime$DayPeriods.DAY.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dry.eCw[SFGameTime$DayPeriods.EVENING.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dry.eCw[SFGameTime$DayPeriods.NIGHT.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

