// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.io.xml.objectdescparser.QuestErrors;

public class iba {
    public static final /* synthetic */ int[] iIv;

    static {
        iIv = new int[QuestErrors.values().length];
        try {
            iba.iIv[QuestErrors.SHOW_ALL_ERRORS.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iba.iIv[QuestErrors.INVALID_CHAIN_QUESTS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iba.iIv[QuestErrors.FILENAME_NOT_FOUND.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iba.iIv[QuestErrors.TARGET_RESOURCE_TYPE_INVALID_FOR_QUEST.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iba.iIv[QuestErrors.MARKER_INVALID.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iba.iIv[QuestErrors.MARKER_ON_INVALID_TILE.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iba.iIv[QuestErrors.MARKER_POSITION_OUT_OF_AREA.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iba.iIv[QuestErrors.MONSTER_NOT_REGISTERED.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iba.iIv[QuestErrors.MARKERS_FOR_TARGETS_NOT_DEFINED.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iba.iIv[QuestErrors.TARGETS_NOT_DEFINED.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iba.iIv[QuestErrors.SUB_QUEST_ID_INVALID.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iba.iIv[QuestErrors.SUB_QUEST_NOT_IN_COMPLEX_QUEST.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iba.iIv[QuestErrors.QUEST_ITEM_INVALID.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iba.iIv[QuestErrors.QUEST_NAME_NOT_FOUND.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iba.iIv[QuestErrors.NO_SUB_QUESTS_SPECIFIED.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iba.iIv[QuestErrors.RESOURCE_INVALID.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iba.iIv[QuestErrors.REWARD_RESOURCE_TYPE_INVALID.ordinal()] = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iba.iIv[QuestErrors.REWARDS_MISSING.ordinal()] = 18;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iba.iIv[QuestErrors.SKILL_INVALID.ordinal()] = 19;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iba.iIv[QuestErrors.SKILL_MISSING.ordinal()] = 20;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iba.iIv[QuestErrors.NON_EXISTING_SOURCE_TILE.ordinal()] = 21;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iba.iIv[QuestErrors.SPAWNPOINT_FILE_INVALID.ordinal()] = 22;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iba.iIv[QuestErrors.TARGET_VENDOR_NOT_SPECIFIED.ordinal()] = 23;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iba.iIv[QuestErrors.TARGET_VENDOR_UNREGISTERED_FOR_TARGET_TILE.ordinal()] = 24;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iba.iIv[QuestErrors.TARGET_ITEM_NOT_FOUND.ordinal()] = 25;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iba.iIv[QuestErrors.SOURCE_TILE_NOT_SET.ordinal()] = 26;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iba.iIv[QuestErrors.SPAWNPOINT_INVALID.ordinal()] = 27;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iba.iIv[QuestErrors.TARGET_TILE_WITH_NO_SPAWNPOINTS.ordinal()] = 28;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iba.iIv[QuestErrors.QUEST_FILES_ONLY_UNDER_LOCAL_FILESYSTEM.ordinal()] = 29;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iba.iIv[QuestErrors.CHAIN_QUESTS_WITH_TARGET_VENDOR.ordinal()] = 30;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iba.iIv[QuestErrors.TARGET_TILE_INVALID.ordinal()] = 31;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iba.iIv[QuestErrors.SUB_QUEST_ALREADY_IN_USE.ordinal()] = 32;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iba.iIv[QuestErrors.TARGET_QUEST_ITEM_NOT_SET_IN_AGON.ordinal()] = 33;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

