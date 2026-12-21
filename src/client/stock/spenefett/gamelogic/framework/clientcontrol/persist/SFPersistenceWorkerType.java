// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.persist;

public final class SFPersistenceWorkerType
extends Enum {
    public static final /* enum */ SFPersistenceWorkerType GET_GUID_RANGE = new SFPersistenceWorkerType("GET_GUID_RANGE", 0);
    public static final /* enum */ SFPersistenceWorkerType GET_CATEGORY_GUIDS = new SFPersistenceWorkerType("GET_CATEGORY_GUIDS", 1);
    public static final /* enum */ SFPersistenceWorkerType LOAD_SINGLE_OBJECT = new SFPersistenceWorkerType("LOAD_SINGLE_OBJECT", 2);
    public static final /* enum */ SFPersistenceWorkerType LOAD_MULTIPLE_OBJECTS = new SFPersistenceWorkerType("LOAD_MULTIPLE_OBJECTS", 3);
    public static final /* enum */ SFPersistenceWorkerType LOAD_REMOTE_INVENTORY_ITEMS = new SFPersistenceWorkerType("LOAD_REMOTE_INVENTORY_ITEMS", 4);
    public static final /* enum */ SFPersistenceWorkerType WRITE_SINGLE_OBJECT = new SFPersistenceWorkerType("WRITE_SINGLE_OBJECT", 5);
    public static final /* enum */ SFPersistenceWorkerType WRITE_MULTIPLE_OBJECTS = new SFPersistenceWorkerType("WRITE_MULTIPLE_OBJECTS", 6);
    public static final /* enum */ SFPersistenceWorkerType UPDATE_TASK_INFORMATION = new SFPersistenceWorkerType("UPDATE_TASK_INFORMATION", 7);
    public static final /* enum */ SFPersistenceWorkerType UPDATE_BESTIARY = new SFPersistenceWorkerType("UPDATE_BESTIARY", 8);
    public static final /* enum */ SFPersistenceWorkerType DELETE_OBJECT_RANGE = new SFPersistenceWorkerType("DELETE_OBJECT_RANGE", 9);
    public static final /* enum */ SFPersistenceWorkerType DELETE_OBJECT_LIST = new SFPersistenceWorkerType("DELETE_OBJECT_LIST", 10);
    public static final /* enum */ SFPersistenceWorkerType GET_ACCOUNT_INFO = new SFPersistenceWorkerType("GET_ACCOUNT_INFO", 11);
    public static final /* enum */ SFPersistenceWorkerType GET_CHARACTER_LIST = new SFPersistenceWorkerType("GET_CHARACTER_LIST", 12);
    public static final /* enum */ SFPersistenceWorkerType UPDATE_CHARACTER_IGNORES = new SFPersistenceWorkerType("UPDATE_CHARACTER_IGNORES", 13);
    public static final /* enum */ SFPersistenceWorkerType UPDATE_ACTIVE_QUESTS = new SFPersistenceWorkerType("UPDATE_ACTIVE_QUESTS", 14);
    public static final /* enum */ SFPersistenceWorkerType UPDATE_PLAYER_INFO_TABLE = new SFPersistenceWorkerType("UPDATE_PLAYER_INFO_TABLE", 15);
    public static final /* enum */ SFPersistenceWorkerType UPDATE_NOOB_PROTECTION_TIME = new SFPersistenceWorkerType("UPDATE_NOOB_PROTECTION_TIME", 16);
    public static final /* enum */ SFPersistenceWorkerType CREATE_CHARACTER_IN_DB = new SFPersistenceWorkerType("CREATE_CHARACTER_IN_DB", 17);
    public static final /* enum */ SFPersistenceWorkerType DELETE_CHARACTER_IN_DB = new SFPersistenceWorkerType("DELETE_CHARACTER_IN_DB", 18);
    public static final /* enum */ SFPersistenceWorkerType UPDATE_CLAN_BAN_LIST = new SFPersistenceWorkerType("UPDATE_CLAN_BAN_LIST", 19);
    public static final /* enum */ SFPersistenceWorkerType UPDATE_CLAN_VAULT_LIST = new SFPersistenceWorkerType("UPDATE_CLAN_VAULT_LIST", 20);
    public static final /* enum */ SFPersistenceWorkerType LOAD_PLAYER_DB_PERSISTENCE = new SFPersistenceWorkerType("LOAD_PLAYER_DB_PERSISTENCE", 21);
    public static final /* enum */ SFPersistenceWorkerType COLLECT_INVENTORY_ATTRIBUTES = new SFPersistenceWorkerType("COLLECT_INVENTORY_ATTRIBUTES", 22);
    public static final /* enum */ SFPersistenceWorkerType REMOVE_PHYSICAL_OBJECTS = new SFPersistenceWorkerType("REMOVE_PHYSICAL_OBJECTS", 23);
    public static final /* enum */ SFPersistenceWorkerType CREATE_OBJECT = new SFPersistenceWorkerType("CREATE_OBJECT", 24);
    public static final /* enum */ SFPersistenceWorkerType GAMELOGIC_SERVER_POST_INIT = new SFPersistenceWorkerType("GAMELOGIC_SERVER_POST_INIT", 25);
    public static final /* enum */ SFPersistenceWorkerType REQUEST_SAVE = new SFPersistenceWorkerType("REQUEST_SAVE", 26);
    public static final /* enum */ SFPersistenceWorkerType SINGLE_QUERY = new SFPersistenceWorkerType("SINGLE_QUERY", 27);
    public static final /* enum */ SFPersistenceWorkerType MEDITATION_SCAN = new SFPersistenceWorkerType("MEDITATION_SCAN", 28);
    public static final /* enum */ SFPersistenceWorkerType MICROTRANSACION_SCAN = new SFPersistenceWorkerType("MICROTRANSACION_SCAN", 29);
    public static final /* enum */ SFPersistenceWorkerType ANNOUNCEMENT_SCAN = new SFPersistenceWorkerType("ANNOUNCEMENT_SCAN", 30);
    public static final /* enum */ SFPersistenceWorkerType LOAD_ONE_PSO = new SFPersistenceWorkerType("LOAD_ONE_PSO", 31);
    public static final /* enum */ SFPersistenceWorkerType LOAD_ONE_ALLIANCE = new SFPersistenceWorkerType("LOAD_ONE_ALLIANCE", 32);
    public static final /* enum */ SFPersistenceWorkerType LOAD_ONE_CLAN = new SFPersistenceWorkerType("LOAD_ONE_CLAN", 33);
    public static final /* enum */ SFPersistenceWorkerType LOAD_ONE_CHARACTER = new SFPersistenceWorkerType("LOAD_ONE_CHARACTER", 34);
    public static final /* enum */ SFPersistenceWorkerType SAVE_ONE_CHARACTER = new SFPersistenceWorkerType("SAVE_ONE_CHARACTER", 35);
    public static final /* enum */ SFPersistenceWorkerType LOAD_ONE_GLYPH = new SFPersistenceWorkerType("LOAD_ONE_GLYPH", 36);
    public static final /* enum */ SFPersistenceWorkerType SAVE_ONE_GLYPH = new SFPersistenceWorkerType("SAVE_ONE_GLYPH", 37);
    public static final /* enum */ SFPersistenceWorkerType LOAD_ONE_LEASE = new SFPersistenceWorkerType("LOAD_ONE_LEASE", 38);
    public static final /* enum */ SFPersistenceWorkerType SAVE_ONE_LEASE = new SFPersistenceWorkerType("SAVE_ONE_LEASE", 39);
    public static final /* enum */ SFPersistenceWorkerType DELETE_ONE_LEASE = new SFPersistenceWorkerType("DELETE_ONE_LEASE", 40);
    public static final /* enum */ SFPersistenceWorkerType SAVE_INSTANCE_HOST = new SFPersistenceWorkerType("SAVE_INSTANCE_HOST", 41);
    public static final /* enum */ SFPersistenceWorkerType DELETE_INSTANCE_HOST = new SFPersistenceWorkerType("DELETE_INSTANCE_HOST", 42);
    public static final /* enum */ SFPersistenceWorkerType LOAD_INSTANCE_HOSTS = new SFPersistenceWorkerType("LOAD_INSTANCE_HOSTS", 43);
    public static final /* enum */ SFPersistenceWorkerType SAVE_ONE_LOCAL_STORAGE = new SFPersistenceWorkerType("SAVE_ONE_LOCAL_STORAGE", 44);
    public static final /* enum */ SFPersistenceWorkerType SAVE_ALL_SPAWNABLES = new SFPersistenceWorkerType("SAVE_ALL_SPAWNABLES", 45);
    public static final /* enum */ SFPersistenceWorkerType CREATE_NEW_CHARACTER = new SFPersistenceWorkerType("CREATE_NEW_CHARACTER", 46);
    public static final /* enum */ SFPersistenceWorkerType LOAD_CLAN_COMPONENT = new SFPersistenceWorkerType("LOAD_CLAN_COMPONENT", 47);
    public static final /* enum */ SFPersistenceWorkerType LOAD_CLAN_CONQUEST = new SFPersistenceWorkerType("LOAD_CLAN_CONQUEST", 48);
    public static final /* enum */ SFPersistenceWorkerType LOAD_ONE_CITY = new SFPersistenceWorkerType("LOAD_ONE_CITY", 49);
    public static final /* enum */ SFPersistenceWorkerType LOAD_ONE_PLAYER_VILLAGE = new SFPersistenceWorkerType("LOAD_ONE_PLAYER_VILLAGE", 50);
    public static final /* enum */ SFPersistenceWorkerType LOAD_ONE_LOCAL_STORAGE = new SFPersistenceWorkerType("LOAD_ONE_LOCAL_STORAGE", 51);
    public static final /* enum */ SFPersistenceWorkerType LOAD_ONE_FORTRESS = new SFPersistenceWorkerType("LOAD_ONE_FORTRESS", 52);
    public static final /* enum */ SFPersistenceWorkerType LOAD_SPAWNABLE_COLLECTION = new SFPersistenceWorkerType("LOAD_SPAWNABLE_COLLECTION", 53);
    public static final /* enum */ SFPersistenceWorkerType STORE_REIMBURSED_ITEM = new SFPersistenceWorkerType("STORE_REIMBURSED_ITEM", 54);
    public static final /* enum */ SFPersistenceWorkerType CHARACTER_TO_SQL = new SFPersistenceWorkerType("CHARACTER_TO_SQL", 55);
    public static final /* enum */ SFPersistenceWorkerType EXPIRE_ONE_CHARACTER = new SFPersistenceWorkerType("EXPIRE_ONE_CHARACTER", 56);
    public static final /* enum */ SFPersistenceWorkerType RESTORE_ONE_CHARACTER = new SFPersistenceWorkerType("RESTORE_ONE_CHARACTER", 57);
    public static final /* enum */ SFPersistenceWorkerType EXPORT_ONE_CHARACTER = new SFPersistenceWorkerType("EXPORT_ONE_CHARACTER", 58);
    public static final /* enum */ SFPersistenceWorkerType BUILD_STORABLES_FROM_SQL = new SFPersistenceWorkerType("BUILD_STORABLES_FROM_SQL", 59);
    public static final /* enum */ SFPersistenceWorkerType DELETE_ONE_CLAN = new SFPersistenceWorkerType("DELETE_ONE_CLAN", 60);
    public static final /* enum */ SFPersistenceWorkerType READ_CHARACTER_OFFLINE_DATA = new SFPersistenceWorkerType("READ_CHARACTER_OFFLINE_DATA", 61);
    public static final /* enum */ SFPersistenceWorkerType LOAD_ONE_OBELISK = new SFPersistenceWorkerType("LOAD_ONE_OBELISK", 62);
    public static final /* enum */ SFPersistenceWorkerType LOAD_ALL_ALLIANCES = new SFPersistenceWorkerType("LOAD_ALL_ALLIANCES", 63);
    public static final /* enum */ SFPersistenceWorkerType LOAD_ALL_CLANS = new SFPersistenceWorkerType("LOAD_ALL_CLANS", 64);
    public static final /* enum */ SFPersistenceWorkerType LOAD_ALL_PSO = new SFPersistenceWorkerType("LOAD_ALL_PSO", 65);
    public static final /* enum */ SFPersistenceWorkerType SAVE_ALL_CHARACTERS = new SFPersistenceWorkerType("SAVE_ALL_CHARACTERS", 66);
    public static final /* enum */ SFPersistenceWorkerType LOAD_ALL_CLAN_COMPONENTS = new SFPersistenceWorkerType("LOAD_ALL_CLAN_COMPONENTS", 67);
    public static final /* enum */ SFPersistenceWorkerType LOAD_ALL_CLAN_CONQUESTS = new SFPersistenceWorkerType("LOAD_ALL_CLAN_CONQUESTS", 68);
    public static final /* enum */ SFPersistenceWorkerType LOAD_ALL_CITIES = new SFPersistenceWorkerType("LOAD_ALL_CITIES", 69);
    public static final /* enum */ SFPersistenceWorkerType LOAD_ALL_PLAYER_VILLAGES = new SFPersistenceWorkerType("LOAD_ALL_PLAYER_VILLAGES", 70);
    public static final /* enum */ SFPersistenceWorkerType LOAD_ALL_LOCAL_STORAGE = new SFPersistenceWorkerType("LOAD_ALL_LOCAL_STORAGE", 71);
    public static final /* enum */ SFPersistenceWorkerType LOAD_ALL_FORTRESSES = new SFPersistenceWorkerType("LOAD_ALL_FORTRESSES", 72);
    public static final /* enum */ SFPersistenceWorkerType LOAD_ALL_SPAWNABLES = new SFPersistenceWorkerType("LOAD_ALL_SPAWNABLES", 73);
    public static final /* enum */ SFPersistenceWorkerType LOAD_ALL_OBELISKS = new SFPersistenceWorkerType("LOAD_ALL_OBELISKS", 74);
    public static final /* enum */ SFPersistenceWorkerType SAVE_ALL_ALLIANCES = new SFPersistenceWorkerType("SAVE_ALL_ALLIANCES", 75);
    public static final /* enum */ SFPersistenceWorkerType SAVE_ALL_CLANS = new SFPersistenceWorkerType("SAVE_ALL_CLANS", 76);
    public static final /* enum */ SFPersistenceWorkerType SAVE_ALL_CITIES = new SFPersistenceWorkerType("SAVE_ALL_CITIES", 77);
    public static final /* enum */ SFPersistenceWorkerType SAVE_ALL_PLAYER_VILLAGES = new SFPersistenceWorkerType("SAVE_ALL_PLAYER_VILLAGES", 78);
    public static final /* enum */ SFPersistenceWorkerType SAVE_ALL_FORTRESSES = new SFPersistenceWorkerType("SAVE_ALL_FORTRESSES", 79);
    public static final /* enum */ SFPersistenceWorkerType SAVE_ALL_OBELISKS = new SFPersistenceWorkerType("SAVE_ALL_OBELISKS", 80);
    public static final /* enum */ SFPersistenceWorkerType SAVE_GLOBALLOOT = new SFPersistenceWorkerType("SAVE_GLOBALLOOT", 81);
    public static final /* enum */ SFPersistenceWorkerType REQUEST_MULTIPLE_SAVES = new SFPersistenceWorkerType("REQUEST_MULTIPLE_SAVES", 82);
    public static final /* enum */ SFPersistenceWorkerType GAMELOGIC_SERVER_STARTUP = new SFPersistenceWorkerType("GAMELOGIC_SERVER_STARTUP", 83);
    public static final /* enum */ SFPersistenceWorkerType GAMELOGIC_SERVER_SAVE_ALL = new SFPersistenceWorkerType("GAMELOGIC_SERVER_SAVE_ALL", 84);
    public static final /* enum */ SFPersistenceWorkerType GAMELOGIC_DISTRIBUTOR_STARTUP = new SFPersistenceWorkerType("GAMELOGIC_DISTRIBUTOR_STARTUP", 85);
    public static final /* enum */ SFPersistenceWorkerType GAMELOGIC_DISTRIBUTOR_SAVE_ALL = new SFPersistenceWorkerType("GAMELOGIC_DISTRIBUTOR_SAVE_ALL", 86);
    public static final /* enum */ SFPersistenceWorkerType GAMELOGIC_DISTRIBUTOR_SCHEDULED_JOBS = new SFPersistenceWorkerType("GAMELOGIC_DISTRIBUTOR_SCHEDULED_JOBS", 87);
    public static final /* enum */ SFPersistenceWorkerType EXPIRE_ALL_CHARACTERS = new SFPersistenceWorkerType("EXPIRE_ALL_CHARACTERS", 88);
    public static final /* enum */ SFPersistenceWorkerType RESTORE_ALL_CHARACTERS = new SFPersistenceWorkerType("RESTORE_ALL_CHARACTERS", 89);
    public static final /* enum */ SFPersistenceWorkerType EXPORT_ALL_CHARACTERS = new SFPersistenceWorkerType("EXPORT_ALL_CHARACTERS", 90);
    public static final /* enum */ SFPersistenceWorkerType IMPORT_ALL_CHARACTERS = new SFPersistenceWorkerType("IMPORT_ALL_CHARACTERS", 91);
    public static final /* enum */ SFPersistenceWorkerType GAMELOGIC_SERVER_PERSISTENCE_MANAGER = new SFPersistenceWorkerType("GAMELOGIC_SERVER_PERSISTENCE_MANAGER", 92);
    public static final /* enum */ SFPersistenceWorkerType GAMELOGIC_DISTRIBUTOR_PERSISTENCE_MANAGER = new SFPersistenceWorkerType("GAMELOGIC_DISTRIBUTOR_PERSISTENCE_MANAGER", 93);
    public static final /* enum */ SFPersistenceWorkerType LOAD_ACTIVE_LEASES = new SFPersistenceWorkerType("LOAD_ACTIVE_LEASES", 94);
    public static final SFPersistenceWorkerType[] VALUES;
    private static final /* synthetic */ SFPersistenceWorkerType[] ffz;

    public static SFPersistenceWorkerType[] values() {
        return (SFPersistenceWorkerType[])ffz.clone();
    }

    public static SFPersistenceWorkerType valueOf(String string) {
        return Enum.valueOf(SFPersistenceWorkerType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFPersistenceWorkerType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFPersistenceWorkerType[] bml() {
        return new SFPersistenceWorkerType[]{GET_GUID_RANGE, GET_CATEGORY_GUIDS, LOAD_SINGLE_OBJECT, LOAD_MULTIPLE_OBJECTS, LOAD_REMOTE_INVENTORY_ITEMS, WRITE_SINGLE_OBJECT, WRITE_MULTIPLE_OBJECTS, UPDATE_TASK_INFORMATION, UPDATE_BESTIARY, DELETE_OBJECT_RANGE, DELETE_OBJECT_LIST, GET_ACCOUNT_INFO, GET_CHARACTER_LIST, UPDATE_CHARACTER_IGNORES, UPDATE_ACTIVE_QUESTS, UPDATE_PLAYER_INFO_TABLE, UPDATE_NOOB_PROTECTION_TIME, CREATE_CHARACTER_IN_DB, DELETE_CHARACTER_IN_DB, UPDATE_CLAN_BAN_LIST, UPDATE_CLAN_VAULT_LIST, LOAD_PLAYER_DB_PERSISTENCE, COLLECT_INVENTORY_ATTRIBUTES, REMOVE_PHYSICAL_OBJECTS, CREATE_OBJECT, GAMELOGIC_SERVER_POST_INIT, REQUEST_SAVE, SINGLE_QUERY, MEDITATION_SCAN, MICROTRANSACION_SCAN, ANNOUNCEMENT_SCAN, LOAD_ONE_PSO, LOAD_ONE_ALLIANCE, LOAD_ONE_CLAN, LOAD_ONE_CHARACTER, SAVE_ONE_CHARACTER, LOAD_ONE_GLYPH, SAVE_ONE_GLYPH, LOAD_ONE_LEASE, SAVE_ONE_LEASE, DELETE_ONE_LEASE, SAVE_INSTANCE_HOST, DELETE_INSTANCE_HOST, LOAD_INSTANCE_HOSTS, SAVE_ONE_LOCAL_STORAGE, SAVE_ALL_SPAWNABLES, CREATE_NEW_CHARACTER, LOAD_CLAN_COMPONENT, LOAD_CLAN_CONQUEST, LOAD_ONE_CITY, LOAD_ONE_PLAYER_VILLAGE, LOAD_ONE_LOCAL_STORAGE, LOAD_ONE_FORTRESS, LOAD_SPAWNABLE_COLLECTION, STORE_REIMBURSED_ITEM, CHARACTER_TO_SQL, EXPIRE_ONE_CHARACTER, RESTORE_ONE_CHARACTER, EXPORT_ONE_CHARACTER, BUILD_STORABLES_FROM_SQL, DELETE_ONE_CLAN, READ_CHARACTER_OFFLINE_DATA, LOAD_ONE_OBELISK, LOAD_ALL_ALLIANCES, LOAD_ALL_CLANS, LOAD_ALL_PSO, SAVE_ALL_CHARACTERS, LOAD_ALL_CLAN_COMPONENTS, LOAD_ALL_CLAN_CONQUESTS, LOAD_ALL_CITIES, LOAD_ALL_PLAYER_VILLAGES, LOAD_ALL_LOCAL_STORAGE, LOAD_ALL_FORTRESSES, LOAD_ALL_SPAWNABLES, LOAD_ALL_OBELISKS, SAVE_ALL_ALLIANCES, SAVE_ALL_CLANS, SAVE_ALL_CITIES, SAVE_ALL_PLAYER_VILLAGES, SAVE_ALL_FORTRESSES, SAVE_ALL_OBELISKS, SAVE_GLOBALLOOT, REQUEST_MULTIPLE_SAVES, GAMELOGIC_SERVER_STARTUP, GAMELOGIC_SERVER_SAVE_ALL, GAMELOGIC_DISTRIBUTOR_STARTUP, GAMELOGIC_DISTRIBUTOR_SAVE_ALL, GAMELOGIC_DISTRIBUTOR_SCHEDULED_JOBS, EXPIRE_ALL_CHARACTERS, RESTORE_ALL_CHARACTERS, EXPORT_ALL_CHARACTERS, IMPORT_ALL_CHARACTERS, GAMELOGIC_SERVER_PERSISTENCE_MANAGER, GAMELOGIC_DISTRIBUTOR_PERSISTENCE_MANAGER, LOAD_ACTIVE_LEASES};
    }

    static {
        ffz = SFPersistenceWorkerType.bml();
        VALUES = SFPersistenceWorkerType.values();
    }
}

