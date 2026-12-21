// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;

class bwa {
    static final /* synthetic */ int[] nji;

    static {
        nji = new int[SFFunctionConstants$FunctionObjectTypes.values().length];
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.APPLY_BOOLEAN_MODIFIER.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.AREA_DURATION_EFFECT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.AREA_INFINITE_EFFECT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.AREA_INSTANT_EFFECT.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.AREA_PICKUP_SPAWNER.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.AREA_TIMED_EFFECT.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.CHANGE_VISUAL_FEATURE.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.CONSTRUCT_SPAWNER.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.CONSUME_DRINK.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.CONSUME_FOOD.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.CORPSE_SPAWNER.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.CRAFTING.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.OPEN_PACKAGE.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.CREATE_RESOURCE.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.CREATURE_SPAWNER.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.ENCHANTING.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.SLOT_GEM.ordinal()] = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.EQUIPMENT_CREATOR.ordinal()] = 18;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.FLAME_THROWER.ordinal()] = 19;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.GANK_CREATURE.ordinal()] = 20;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.GUARD_TOWER.ordinal()] = 21;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.LINE_INSTANT_EFFECT.ordinal()] = 22;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.PERFORM_ADVANCED_EFFECT.ordinal()] = 23;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.PERFORM_LEECH_EFFECT.ordinal()] = 24;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.PERFORM_MARKING_EFFECT.ordinal()] = 25;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.PERFORM_REFLECT_EFFECT.ordinal()] = 26;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.PERFORM_FEATHER_FALL_EFFECT.ordinal()] = 27;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.PERFORM_RESTING_EFFECT.ordinal()] = 28;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.PERFORM_CAMPING_EFFECT.ordinal()] = 29;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.PERFORM_SIMPLE_EFFECT.ordinal()] = 30;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.PLAY_MONSTER.ordinal()] = 31;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.READ_MANUAL.ordinal()] = 32;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.RESEARCH.ordinal()] = 33;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.SCHEMATIC.ordinal()] = 34;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.RECALL_OF_PLAYER.ordinal()] = 35;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.REMOVE_INVENTORY_ITEM.ordinal()] = 36;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.RESOURCE_MESH_SPAWNER.ordinal()] = 37;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.RESOURCE_SPAWNER.ordinal()] = 38;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.RESOURCE_UNSPAWNER.ordinal()] = 39;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.REVIVE_CREATURE.ordinal()] = 40;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.MUG_CREATURE.ordinal()] = 41;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.SET_GODMODE_OF_PLAYER.ordinal()] = 42;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.SET_PLAYER_ACCESS_LEVEL.ordinal()] = 43;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.SHEATHE_INVENTORY_ITEM.ordinal()] = 44;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.SKILL_CREATOR.ordinal()] = 45;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.SKINNING.ordinal()] = 46;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.SUMMON_OBJECT.ordinal()] = 47;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.SUMMON_PLAYER.ordinal()] = 48;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.TELEPORT_TO_PLAYER.ordinal()] = 49;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.TELEPORT_TO_POSITION.ordinal()] = 50;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.UNSHEATHE_INVENTORY_ITEM.ordinal()] = 51;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.USE_ITEM.ordinal()] = 52;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.USE_OBJECT.ordinal()] = 53;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.PING_WAYPOINT.ordinal()] = 54;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bwa.nji[SFFunctionConstants$FunctionObjectTypes.PING_CLAN_WAYPOINT.ordinal()] = 55;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

