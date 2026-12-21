// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFGlobalLootManager$DATABASE_ACTIONS;

class buo {
    static final /* synthetic */ int[] cRC;

    static {
        cRC = new int[SFGlobalLootManager$DATABASE_ACTIONS.values().length];
        try {
            buo.cRC[SFGlobalLootManager$DATABASE_ACTIONS.LOAD_GLOBAL_LOOT_LIST.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buo.cRC[SFGlobalLootManager$DATABASE_ACTIONS.SAVE_GLOBAL_LOOT_LIST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buo.cRC[SFGlobalLootManager$DATABASE_ACTIONS.ROWS_COUNT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            buo.cRC[SFGlobalLootManager$DATABASE_ACTIONS.FLUSH_TO_DB.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

