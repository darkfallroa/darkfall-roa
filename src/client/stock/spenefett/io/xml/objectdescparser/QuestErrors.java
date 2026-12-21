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
    private static final /* synthetic */ QuestErrors[] bhul;

    public static QuestErrors[] values() {
        return (QuestErrors[])bhul.clone();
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

    public static final QuestErrors getValueByOrdinal(int n) {
        return Values[n];
    }

    public static final int getValueCount() {
        return Values.length;
    }

    public final String getErrorName() {
        switch (this.ordinal()) {
            case 0: {
                return "Show all error types";
            }
            case 1: {
                return "Wrong quest types as chain quests";
            }
            case 2: {
                return "Filename missing";
            }
            case 15: {
                return "Target resources invalid";
            }
            case 17: {
                return "Invalid markers";
            }
            case 20: {
                return "Marker on invalid tile";
            }
            case 16: {
                return "Marker out of given area limits";
            }
            case 23: {
                return "Target monsters not registered";
            }
            case 10: {
                return "Target Marker missing";
            }
            case 9: {
                return "Targets missing";
            }
            case 7: {
                return "Complex Quests With Not Existing SubQuests In DB";
            }
            case 8: {
                return "SubQuest not a child in any complex quest";
            }
            case 19: {
                return "Delivery Quests With Invalid Quest Items";
            }
            case 3: {
                return "Quest name missing";
            }
            case 6: {
                return "Complex Quests With No Subquests";
            }
            case 18: {
                return "Invalid Resources";
            }
            case 13: {
                return "Invalid Rewards";
            }
            case 12: {
                return "Rewards missing";
            }
            case 25: {
                return "Invalid Skill";
            }
            case 24: {
                return "Skill missing";
            }
            case 5: {
                return "Invalid source tile";
            }
            case 21: {
                return "Invalid spawnpoint files";
            }
            case 11: {
                return "Target vendor missing";
            }
            case 26: {
                return "Target vendor missing from tile";
            }
            case 28: {
                return "Target items unregistered";
            }
            case 4: {
                return "Source tile missing";
            }
            case 22: {
                return "Invalid Spawnpoints";
            }
            case 27: {
                return "Marker shows on tile with no spawnpoints";
            }
            case 29: {
                return "Quest only under local file system";
            }
            case 14: {
                return "Chain quests with target vendor";
            }
            case 30: {
                return "Invalid Target Tile";
            }
            case 31: {
                return "Sub quest in use in another complex";
            }
            case 32: {
                return "Quest item has not been set in world of Agon.";
            }
        }
        assert (false);
        return "Unknown";
    }

    private static /* synthetic */ QuestErrors[] qny() {
        return new QuestErrors[]{SHOW_ALL_ERRORS, INVALID_CHAIN_QUESTS, FILENAME_NOT_FOUND, QUEST_NAME_NOT_FOUND, SOURCE_TILE_NOT_SET, NON_EXISTING_SOURCE_TILE, NO_SUB_QUESTS_SPECIFIED, SUB_QUEST_ID_INVALID, SUB_QUEST_NOT_IN_COMPLEX_QUEST, TARGETS_NOT_DEFINED, MARKERS_FOR_TARGETS_NOT_DEFINED, TARGET_VENDOR_NOT_SPECIFIED, REWARDS_MISSING, REWARD_RESOURCE_TYPE_INVALID, CHAIN_QUESTS_WITH_TARGET_VENDOR, TARGET_RESOURCE_TYPE_INVALID_FOR_QUEST, MARKER_POSITION_OUT_OF_AREA, MARKER_INVALID, RESOURCE_INVALID, QUEST_ITEM_INVALID, MARKER_ON_INVALID_TILE, SPAWNPOINT_FILE_INVALID, SPAWNPOINT_INVALID, MONSTER_NOT_REGISTERED, SKILL_MISSING, SKILL_INVALID, TARGET_VENDOR_UNREGISTERED_FOR_TARGET_TILE, TARGET_TILE_WITH_NO_SPAWNPOINTS, TARGET_ITEM_NOT_FOUND, QUEST_FILES_ONLY_UNDER_LOCAL_FILESYSTEM, TARGET_TILE_INVALID, SUB_QUEST_ALREADY_IN_USE, TARGET_QUEST_ITEM_NOT_SET_IN_AGON};
    }

    static {
        bhul = QuestErrors.qny();
        Values = (QuestErrors[])QuestErrors.class.getEnumConstants();
    }
}

