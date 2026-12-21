// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.constraint;

public enum SFConstraintConstants$ConstraintTypes {
    ALIGNMENT_CONSTRAINT,
    ATTRIBUTE_BOOLEAN_VALUE_CONSTRAINT,
    ATTRIBUTE_FUNCTION_VALUE_CONSTRAINT,
    ATTRIBUTE_MODIFICATION_CONSTRAINT,
    ATTRIBUTE_MOVEMENT_CONSTRAINT,
    ATTRIBUTE_PERFORMING_CONSTRAINT,
    ATTRIBUTE_VALUE_CONSTRAINT,
    CONQUEST_CONSTRAINT,
    CRAFTING_INGREDIENT_CONSTRAINT,
    CRAFTING_REQUIREMENT_CONSTRAINT,
    DISTANCE_TO_POSITION_CONSTRAINT,
    DISTANCE_TO_WORKSTATION_CONSTRAINT,
    DISTANCE_TO_INITIAL_POSITION_CONSTRAINT,
    EFFECT_EVENT_CONSTRAINT,
    ENCHANTING_INGREDIENT_CONSTRAINT,
    EVENT_CONSTRAINT,
    HOUSE_CONSTRAINT,
    INVENTORY_ITEM_CONSTRAINT,
    INVENTORY_ITEM_IN_LAYER_CONSTRAINT,
    INVENTORY_WEIGHT_CONSTRAINT,
    OBJECT_STATE_MULTI_VALUE_CONSTRAINT,
    OBJECT_STATE_SENSOR_CONSTRAINT,
    OBJECT_STATE_VALUE_CONSTRAINT,
    OBJECT_VELOCITY_CONSTRAINT,
    PERFORMING_TIMER_CONSTRAINT,
    RESOURCE_COMBINATION_QUANTITY_CONSTRAINT,
    RESOURCE_FUNCTION_QUANTITY_CONSTRAINT,
    RESOURCE_QUANTITY_CONSTRAINT,
    SKILL_FUNCTION_CHECK_EVENT_CONSTRAINT,
    SKILL_LEVEL_FUNCTION_VALUE_CONSTRAINT,
    SKILL_LEVEL_VALUE_CONSTRAINT,
    SKILL_START_CONSTRAINT,
    SPECIAL_CHECK_CONSTRAINT,
    STAMINA_CONSUME_PERFORMING_CONSTRAINT,
    TARGETING_CONSTRAINT,
    TARGETING_DISTANCE_CONSTRAINT,
    TRADE_ROUTE_CONSTRAINT,
    UNSPAWNABLE_CLIENT_CHECK_CONSTRAINT,
    UNSPAWNABLE_SENSOR_CONSTRAINT,
    WATER_CONTACT_MODE_CONSTRAINT,
    TIME_AFTER_LAST_SUCCESS;


    public static SFConstraintConstants$ConstraintTypes getConstraintType(String string) {
        if (string == null) {
            dkh.c(5, "ConstraintTypes", "getConstraintType() ConstraintName is null.");
            return null;
        }
        SFConstraintConstants$ConstraintTypes[] sFConstraintConstants$ConstraintTypesArray = SFConstraintConstants$ConstraintTypes.values();
        int n2 = sFConstraintConstants$ConstraintTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFConstraintConstants$ConstraintTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFConstraintConstants$ConstraintTypesArray[i2];
        }
        dkh.c(5, "ConstraintTypes", "getConstraintType() ConstraintName '" + string + "' is invalid.");
        return null;
    }

    public static boolean isPreventPerformingStateCheck(SFConstraintConstants$ConstraintTypes sFConstraintConstants$ConstraintTypes) {
        if (sFConstraintConstants$ConstraintTypes == null) {
            dkh.c(5, "ConstraintTypes", "isPreventPerformingStateCheck() ConstraintType is null.");
            return true;
        }
        switch (sFConstraintConstants$ConstraintTypes) {
            case INVENTORY_ITEM_IN_LAYER_CONSTRAINT: 
            case OBJECT_VELOCITY_CONSTRAINT: 
            case TARGETING_CONSTRAINT: 
            case TARGETING_DISTANCE_CONSTRAINT: {
                return false;
            }
        }
        return true;
    }

    public static boolean isSupportInvertingCheck(SFConstraintConstants$ConstraintTypes sFConstraintConstants$ConstraintTypes) {
        switch (sFConstraintConstants$ConstraintTypes) {
            case OBJECT_STATE_VALUE_CONSTRAINT: 
            case RESOURCE_QUANTITY_CONSTRAINT: {
                return true;
            }
        }
        return false;
    }

    public static boolean isSupportPerformingCheck(SFConstraintConstants$ConstraintTypes sFConstraintConstants$ConstraintTypes) {
        switch (sFConstraintConstants$ConstraintTypes) {
            case CRAFTING_REQUIREMENT_CONSTRAINT: {
                return false;
            }
        }
        return true;
    }
}

