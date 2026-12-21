// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.resource;

final class SFGlobalLootManager$DATABASE_ACTIONS
extends Enum {
    public static final /* enum */ SFGlobalLootManager$DATABASE_ACTIONS FLUSH_TO_DB = new SFGlobalLootManager$DATABASE_ACTIONS("FLUSH_TO_DB", 0);
    public static final /* enum */ SFGlobalLootManager$DATABASE_ACTIONS LOAD_GLOBAL_LOOT_LIST = new SFGlobalLootManager$DATABASE_ACTIONS("LOAD_GLOBAL_LOOT_LIST", 1);
    public static final /* enum */ SFGlobalLootManager$DATABASE_ACTIONS ROWS_COUNT = new SFGlobalLootManager$DATABASE_ACTIONS("ROWS_COUNT", 2);
    public static final /* enum */ SFGlobalLootManager$DATABASE_ACTIONS SAVE_GLOBAL_LOOT_LIST = new SFGlobalLootManager$DATABASE_ACTIONS("SAVE_GLOBAL_LOOT_LIST", 3);
    public static final /* enum */ SFGlobalLootManager$DATABASE_ACTIONS FLUSH_PERIODIC = new SFGlobalLootManager$DATABASE_ACTIONS("FLUSH_PERIODIC", 4);
    private static final /* synthetic */ SFGlobalLootManager$DATABASE_ACTIONS[] tzy;

    public static SFGlobalLootManager$DATABASE_ACTIONS[] values() {
        return (SFGlobalLootManager$DATABASE_ACTIONS[])tzy.clone();
    }

    public static SFGlobalLootManager$DATABASE_ACTIONS valueOf(String string) {
        return Enum.valueOf(SFGlobalLootManager$DATABASE_ACTIONS.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFGlobalLootManager$DATABASE_ACTIONS() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFGlobalLootManager$DATABASE_ACTIONS[] ifs() {
        return new SFGlobalLootManager$DATABASE_ACTIONS[]{FLUSH_TO_DB, LOAD_GLOBAL_LOOT_LIST, ROWS_COUNT, SAVE_GLOBAL_LOOT_LIST, FLUSH_PERIODIC};
    }

    static {
        tzy = SFGlobalLootManager$DATABASE_ACTIONS.ifs();
    }
}

