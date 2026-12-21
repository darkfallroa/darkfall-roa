// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;

class hmc {
    static final /* synthetic */ int[] fAP;

    static {
        fAP = new int[SFFunctionConstants$FunctionObjectTypes.values().length];
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.APPLY_BOOLEAN_MODIFIER.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.AREA_DURATION_EFFECT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.AREA_INFINITE_EFFECT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.AREA_INSTANT_EFFECT.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.AREA_PICKUP_SPAWNER.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.AREA_TIMED_EFFECT.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.CHANGE_VISUAL_FEATURE.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.CONSTRUCT_SPAWNER.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.CONSUME_DRINK.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.CONSUME_FOOD.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.CORPSE_SPAWNER.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.CRAFTING.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.CREATE_RESOURCE.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.CREATURE_SPAWNER.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.ENCHANTING.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.EQUIPMENT_CREATOR.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.FLAME_THROWER.ordinal()] = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.GANK_CREATURE.ordinal()] = 18;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.GUARD_TOWER.ordinal()] = 19;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.LINE_INSTANT_EFFECT.ordinal()] = 20;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.PERFORM_ADVANCED_EFFECT.ordinal()] = 21;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.PERFORM_LEECH_EFFECT.ordinal()] = 22;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.PERFORM_MARKING_EFFECT.ordinal()] = 23;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.PERFORM_REFLECT_EFFECT.ordinal()] = 24;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.PERFORM_RESTING_EFFECT.ordinal()] = 25;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.PERFORM_SIMPLE_EFFECT.ordinal()] = 26;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.PLAY_MONSTER.ordinal()] = 27;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.READ_MANUAL.ordinal()] = 28;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.RECALL_OF_PLAYER.ordinal()] = 29;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.REMOVE_INVENTORY_ITEM.ordinal()] = 30;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.RESOURCE_MESH_SPAWNER.ordinal()] = 31;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.RESOURCE_SPAWNER.ordinal()] = 32;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.RESOURCE_UNSPAWNER.ordinal()] = 33;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.REVIVE_CREATURE.ordinal()] = 34;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.SET_GODMODE_OF_PLAYER.ordinal()] = 35;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.SET_PLAYER_ACCESS_LEVEL.ordinal()] = 36;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.SHEATHE_INVENTORY_ITEM.ordinal()] = 37;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.SKILL_CREATOR.ordinal()] = 38;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.SKINNING.ordinal()] = 39;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.SUMMON_OBJECT.ordinal()] = 40;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.SUMMON_PLAYER.ordinal()] = 41;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.TELEPORT_TO_PLAYER.ordinal()] = 42;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.TELEPORT_TO_POSITION.ordinal()] = 43;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.UNSHEATHE_INVENTORY_ITEM.ordinal()] = 44;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.USE_ITEM.ordinal()] = 45;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hmc.fAP[SFFunctionConstants$FunctionObjectTypes.USE_OBJECT.ordinal()] = 46;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

