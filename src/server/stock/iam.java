// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.worldbuilder.managers.SFLevelConverter$LevelTypes;
import spenefett.worldbuilder.managers.SFLevelConverter$States;

class iam {
    static final /* synthetic */ int[] iHW;
    static final /* synthetic */ int[] iHX;

    static {
        iHX = new int[SFLevelConverter$LevelTypes.values().length];
        try {
            iam.iHX[SFLevelConverter$LevelTypes.BORDER.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iam.iHX[SFLevelConverter$LevelTypes.DUNGEON.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iam.iHX[SFLevelConverter$LevelTypes.LAND.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iam.iHX[SFLevelConverter$LevelTypes.SEA.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iam.iHX[SFLevelConverter$LevelTypes.TESTING.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        iHW = new int[SFLevelConverter$States.values().length];
        try {
            iam.iHW[SFLevelConverter$States.IDLE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iam.iHW[SFLevelConverter$States.CONVERTING_LEVEL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iam.iHW[SFLevelConverter$States.CREATE_NORMAL_LEVEL.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iam.iHW[SFLevelConverter$States.CREATE_AI_LEVELS.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iam.iHW[SFLevelConverter$States.CREATE_EMPTY_LEVELS.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iam.iHW[SFLevelConverter$States.WAITING_LEVEL_CREATION_AI.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iam.iHW[SFLevelConverter$States.WAITING_LEVEL_CREATION_EMPTY.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iam.iHW[SFLevelConverter$States.WAITING_LEVEL_CREATION_NORMAL.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iam.iHW[SFLevelConverter$States.ALL_DONE.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

