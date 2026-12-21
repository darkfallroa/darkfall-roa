// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.functionobject;

public enum SFFunctionConstants$FunctionObjectTypes {
    APPLY_BOOLEAN_MODIFIER,
    AREA_DURATION_EFFECT,
    AREA_INFINITE_EFFECT,
    AREA_INSTANT_EFFECT,
    AREA_PICKUP_SPAWNER,
    AREA_TIMED_EFFECT,
    CHANGE_VISUAL_FEATURE,
    CONSTRUCT_SPAWNER,
    CONSUME_DRINK,
    CONSUME_FOOD,
    CORPSE_SPAWNER,
    CRAFTING,
    CREATE_RESOURCE,
    CREATURE_SPAWNER,
    ENCHANTING,
    EQUIPMENT_CREATOR,
    FLAME_THROWER,
    GANK_CREATURE,
    GUARD_TOWER,
    LINE_INSTANT_EFFECT,
    PERFORM_ADVANCED_EFFECT,
    PERFORM_LEECH_EFFECT,
    PERFORM_MARKING_EFFECT,
    PERFORM_REFLECT_EFFECT,
    PERFORM_RESTING_EFFECT,
    PERFORM_SIMPLE_EFFECT,
    PLAY_MONSTER,
    READ_MANUAL,
    RECALL_OF_PLAYER,
    REMOVE_INVENTORY_ITEM,
    RESOURCE_MESH_SPAWNER,
    RESOURCE_SPAWNER,
    RESOURCE_UNSPAWNER,
    REVIVE_CREATURE,
    SET_GODMODE_OF_PLAYER,
    SET_PLAYER_ACCESS_LEVEL,
    SHEATHE_INVENTORY_ITEM,
    SKILL_CREATOR,
    SKINNING,
    SUMMON_OBJECT,
    SUMMON_PLAYER,
    TELEPORT_TO_PLAYER,
    TELEPORT_TO_POSITION,
    UNSHEATHE_INVENTORY_ITEM,
    USE_ITEM,
    USE_OBJECT;


    public static String[] getFunctionObjectNames() {
        SFFunctionConstants$FunctionObjectTypes[] sFFunctionConstants$FunctionObjectTypesArray = SFFunctionConstants$FunctionObjectTypes.values();
        String[] stringArray = new String[sFFunctionConstants$FunctionObjectTypesArray.length];
        int n2 = stringArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            stringArray[i2] = sFFunctionConstants$FunctionObjectTypesArray[i2].name();
        }
        return stringArray;
    }

    public static SFFunctionConstants$FunctionObjectTypes getFunctionObjectType(String string) {
        if (string == null) {
            dkh.c(5, "FunctionObjectTypes", "getFunctionObjectType() FunctionObjectName is null.");
            return null;
        }
        SFFunctionConstants$FunctionObjectTypes[] sFFunctionConstants$FunctionObjectTypesArray = SFFunctionConstants$FunctionObjectTypes.values();
        int n2 = sFFunctionConstants$FunctionObjectTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFFunctionConstants$FunctionObjectTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFFunctionConstants$FunctionObjectTypesArray[i2];
        }
        return null;
    }

    public static boolean isSupportReservedGUIDAsSourceObjectGUID(SFFunctionConstants$FunctionObjectTypes sFFunctionConstants$FunctionObjectTypes) {
        switch (sFFunctionConstants$FunctionObjectTypes) {
            case AREA_DURATION_EFFECT: 
            case AREA_INSTANT_EFFECT: 
            case AREA_PICKUP_SPAWNER: 
            case FLAME_THROWER: 
            case GANK_CREATURE: 
            case LINE_INSTANT_EFFECT: 
            case PERFORM_ADVANCED_EFFECT: 
            case PERFORM_SIMPLE_EFFECT: 
            case REVIVE_CREATURE: {
                return true;
            }
        }
        return false;
    }
}

