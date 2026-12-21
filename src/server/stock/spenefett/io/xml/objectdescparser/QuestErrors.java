// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.io.xml.objectdescparser;

public final class QuestErrors
extends Enum {
    public static final /* enum */ QuestErrors SHOW_ALL_ERRORS = new QuestErrors("SHOW_ALL_ERRORS", 0);
    public static final /* enum */ QuestErrors INVALID_CHAIN_QUESTS = new QuestErrors("INVALID_CHAIN_QUESTS", 1);
    public static final /* enum */ QuestErrors FILENAME_NOT_FOUND = new QuestErrors("FILENAME_NOT_FOUND", 2);
    public static final /* enum */ QuestErrors QUEST_NAME_NOT_FOUND = new QuestErrors("QUEST_NAME_NOT_FOUND", 3);
    public static final /* enum */ QuestErrors SOURCE_TILE_NOT_SET = new QuestErrors("SOURCE_TILE_NOT_SET", 4);
    public static final /* enum */ QuestErrors NON_EXISTING_SOURCE_TILE = new QuestErrors("NON_EXISTING_SOURCE_TILE", 5);
    public static final /* enum */ QuestErrors NO_SUB_QUESTS_SPECIFIED = new QuestErrors("NO_SUB_QUESTS_SPECIFIED", 6);
    public static final /* enum */ QuestErrors SUB_QUEST_ID_INVALID = new QuestErrors("SUB_QUEST_ID_INVALID", 7);
    public static final /* enum */ QuestErrors SUB_QUEST_NOT_IN_COMPLEX_QUEST = new QuestErrors("SUB_QUEST_NOT_IN_COMPLEX_QUEST", 8);
    public static final /* enum */ QuestErrors TARGETS_NOT_DEFINED = new QuestErrors("TARGETS_NOT_DEFINED", 9);
    public static final /* enum */ QuestErrors MARKERS_FOR_TARGETS_NOT_DEFINED = new QuestErrors("MARKERS_FOR_TARGETS_NOT_DEFINED", 10);
    public static final /* enum */ QuestErrors TARGET_VENDOR_NOT_SPECIFIED = new QuestErrors("TARGET_VENDOR_NOT_SPECIFIED", 11);
    public static final /* enum */ QuestErrors REWARDS_MISSING = new QuestErrors("REWARDS_MISSING", 12);
    public static final /* enum */ QuestErrors REWARD_RESOURCE_TYPE_INVALID = new QuestErrors("REWARD_RESOURCE_TYPE_INVALID", 13);
    public static final /* enum */ QuestErrors CHAIN_QUESTS_WITH_TARGET_VENDOR = new QuestErrors("CHAIN_QUESTS_WITH_TARGET_VENDOR", 14);
    public static final /* enum */ QuestErrors TARGET_RESOURCE_TYPE_INVALID_FOR_QUEST = new QuestErrors("TARGET_RESOURCE_TYPE_INVALID_FOR_QUEST", 15);
    public static final /* enum */ QuestErrors MARKER_POSITION_OUT_OF_AREA = new QuestErrors("MARKER_POSITION_OUT_OF_AREA", 16);
    public static final /* enum */ QuestErrors MARKER_INVALID = new QuestErrors("MARKER_INVALID", 17);
    public static final /* enum */ QuestErrors RESOURCE_INVALID = new QuestErrors("RESOURCE_INVALID", 18);
    public static final /* enum */ QuestErrors QUEST_ITEM_INVALID = new QuestErrors("QUEST_ITEM_INVALID", 19);
    public static final /* enum */ QuestErrors MARKER_ON_INVALID_TILE = new QuestErrors("MARKER_ON_INVALID_TILE", 20);
    public static final /* enum */ QuestErrors SPAWNPOINT_FILE_INVALID = new QuestErrors("SPAWNPOINT_FILE_INVALID", 21);
    public static final /* enum */ QuestErrors SPAWNPOINT_INVALID = new QuestErrors("SPAWNPOINT_INVALID", 22);
    public static final /* enum */ QuestErrors MONSTER_NOT_REGISTERED = new QuestErrors("MONSTER_NOT_REGISTERED", 23);
    public static final /* enum */ QuestErrors SKILL_MISSING = new QuestErrors("SKILL_MISSING", 24);
    public static final /* enum */ QuestErrors SKILL_INVALID = new QuestErrors("SKILL_INVALID", 25);
    public static final /* enum */ QuestErrors TARGET_VENDOR_UNREGISTERED_FOR_TARGET_TILE = new QuestErrors("TARGET_VENDOR_UNREGISTERED_FOR_TARGET_TILE", 26);
    public static final /* enum */ QuestErrors TARGET_TILE_WITH_NO_SPAWNPOINTS = new QuestErrors("TARGET_TILE_WITH_NO_SPAWNPOINTS", 27);
    public static final /* enum */ QuestErrors TARGET_ITEM_NOT_FOUND = new QuestErrors("TARGET_ITEM_NOT_FOUND", 28);
    public static final /* enum */ QuestErrors QUEST_FILES_ONLY_UNDER_LOCAL_FILESYSTEM = new QuestErrors("QUEST_FILES_ONLY_UNDER_LOCAL_FILESYSTEM", 29);
    public static final /* enum */ QuestErrors TARGET_TILE_INVALID = new QuestErrors("TARGET_TILE_INVALID", 30);
    public static final /* enum */ QuestErrors SUB_QUEST_ALREADY_IN_USE = new QuestErrors("SUB_QUEST_ALREADY_IN_USE", 31);
    public static final /* enum */ QuestErrors TARGET_QUEST_ITEM_NOT_SET_IN_AGON = new QuestErrors("TARGET_QUEST_ITEM_NOT_SET_IN_AGON", 32);
    public static QuestErrors[] Values;
    private static final /* synthetic */ QuestErrors[] bqq;

    public static QuestErrors[] values() {
        return (QuestErrors[])bqq.clone();
    }

    public static QuestErrors valueOf(String string) {
        return Enum.valueOf(QuestErrors.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private QuestErrors() {
        void var2_-1;
        void var1_-1;
    }

    public static final QuestErrors getValueByOrdinal(int n2) {
        return Values[n2];
    }

    public static final int getValueCount() {
        return Values.length;
    }

    public final String getErrorName() {
        switch (this) {
            case SHOW_ALL_ERRORS: {
                return "Show all error types";
            }
            case INVALID_CHAIN_QUESTS: {
                return "Wrong quest types as chain quests";
            }
            case FILENAME_NOT_FOUND: {
                return "Filename missing";
            }
            case TARGET_RESOURCE_TYPE_INVALID_FOR_QUEST: {
                return "Target resources invalid";
            }
            case MARKER_INVALID: {
                return "Invalid markers";
            }
            case MARKER_ON_INVALID_TILE: {
                return "Marker on invalid tile";
            }
            case MARKER_POSITION_OUT_OF_AREA: {
                return "Marker out of given area limits";
            }
            case MONSTER_NOT_REGISTERED: {
                return "Target monsters not registered";
            }
            case MARKERS_FOR_TARGETS_NOT_DEFINED: {
                return "Target Marker missing";
            }
            case TARGETS_NOT_DEFINED: {
                return "Targets missing";
            }
            case SUB_QUEST_ID_INVALID: {
                return "Complex Quests With Not Existing SubQuests In DB";
            }
            case SUB_QUEST_NOT_IN_COMPLEX_QUEST: {
                return "SubQuest not a child in any complex quest";
            }
            case QUEST_ITEM_INVALID: {
                return "Delivery Quests With Invalid Quest Items";
            }
            case QUEST_NAME_NOT_FOUND: {
                return "Quest name missing";
            }
            case NO_SUB_QUESTS_SPECIFIED: {
                return "Complex Quests With No Subquests";
            }
            case RESOURCE_INVALID: {
                return "Invalid Resources";
            }
            case REWARD_RESOURCE_TYPE_INVALID: {
                return "Invalid Rewards";
            }
            case REWARDS_MISSING: {
                return "Rewards missing";
            }
            case SKILL_INVALID: {
                return "Invalid Skill";
            }
            case SKILL_MISSING: {
                return "Skill missing";
            }
            case NON_EXISTING_SOURCE_TILE: {
                return "Invalid source tile";
            }
            case SPAWNPOINT_FILE_INVALID: {
                return "Invalid spawnpoint files";
            }
            case TARGET_VENDOR_NOT_SPECIFIED: {
                return "Target vendor missing";
            }
            case TARGET_VENDOR_UNREGISTERED_FOR_TARGET_TILE: {
                return "Target vendor missing from tile";
            }
            case TARGET_ITEM_NOT_FOUND: {
                return "Target items unregistered";
            }
            case SOURCE_TILE_NOT_SET: {
                return "Source tile missing";
            }
            case SPAWNPOINT_INVALID: {
                return "Invalid Spawnpoints";
            }
            case TARGET_TILE_WITH_NO_SPAWNPOINTS: {
                return "Marker shows on tile with no spawnpoints";
            }
            case QUEST_FILES_ONLY_UNDER_LOCAL_FILESYSTEM: {
                return "Quest only under local file system";
            }
            case CHAIN_QUESTS_WITH_TARGET_VENDOR: {
                return "Chain quests with target vendor";
            }
            case TARGET_TILE_INVALID: {
                return "Invalid Target Tile";
            }
            case SUB_QUEST_ALREADY_IN_USE: {
                return "Sub quest in use in another complex";
            }
            case TARGET_QUEST_ITEM_NOT_SET_IN_AGON: {
                return "Quest item has not been set in world of Agon.";
            }
        }
        assert (false);
        return "Unknown";
    }

    static {
        bqq = new QuestErrors[]{SHOW_ALL_ERRORS, INVALID_CHAIN_QUESTS, FILENAME_NOT_FOUND, QUEST_NAME_NOT_FOUND, SOURCE_TILE_NOT_SET, NON_EXISTING_SOURCE_TILE, NO_SUB_QUESTS_SPECIFIED, SUB_QUEST_ID_INVALID, SUB_QUEST_NOT_IN_COMPLEX_QUEST, TARGETS_NOT_DEFINED, MARKERS_FOR_TARGETS_NOT_DEFINED, TARGET_VENDOR_NOT_SPECIFIED, REWARDS_MISSING, REWARD_RESOURCE_TYPE_INVALID, CHAIN_QUESTS_WITH_TARGET_VENDOR, TARGET_RESOURCE_TYPE_INVALID_FOR_QUEST, MARKER_POSITION_OUT_OF_AREA, MARKER_INVALID, RESOURCE_INVALID, QUEST_ITEM_INVALID, MARKER_ON_INVALID_TILE, SPAWNPOINT_FILE_INVALID, SPAWNPOINT_INVALID, MONSTER_NOT_REGISTERED, SKILL_MISSING, SKILL_INVALID, TARGET_VENDOR_UNREGISTERED_FOR_TARGET_TILE, TARGET_TILE_WITH_NO_SPAWNPOINTS, TARGET_ITEM_NOT_FOUND, QUEST_FILES_ONLY_UNDER_LOCAL_FILESYSTEM, TARGET_TILE_INVALID, SUB_QUEST_ALREADY_IN_USE, TARGET_QUEST_ITEM_NOT_SET_IN_AGON};
        Values = (QuestErrors[])QuestErrors.class.getEnumConstants();
    }
}

