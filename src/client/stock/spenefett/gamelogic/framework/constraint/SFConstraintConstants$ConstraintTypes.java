// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.constraint;

public final class SFConstraintConstants$ConstraintTypes
extends Enum {
    public static final /* enum */ SFConstraintConstants$ConstraintTypes ALIGNMENT_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("ALIGNMENT_CONSTRAINT", 0);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes ATTRIBUTE_BOOLEAN_VALUE_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("ATTRIBUTE_BOOLEAN_VALUE_CONSTRAINT", 1);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes ATTRIBUTE_FUNCTION_VALUE_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("ATTRIBUTE_FUNCTION_VALUE_CONSTRAINT", 2);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes ATTRIBUTE_MODIFICATION_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("ATTRIBUTE_MODIFICATION_CONSTRAINT", 3);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes ATTRIBUTE_MOVEMENT_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("ATTRIBUTE_MOVEMENT_CONSTRAINT", 4);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes ATTRIBUTE_PERFORMING_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("ATTRIBUTE_PERFORMING_CONSTRAINT", 5);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes ATTRIBUTE_VALUE_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("ATTRIBUTE_VALUE_CONSTRAINT", 6);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes CONQUEST_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("CONQUEST_CONSTRAINT", 7);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes CRAFTING_INGREDIENT_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("CRAFTING_INGREDIENT_CONSTRAINT", 8);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes CRAFTING_REQUIREMENT_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("CRAFTING_REQUIREMENT_CONSTRAINT", 9);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes DISTANCE_TO_POSITION_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("DISTANCE_TO_POSITION_CONSTRAINT", 10);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes DISTANCE_TO_WORKSTATION_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("DISTANCE_TO_WORKSTATION_CONSTRAINT", 11);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes DISTANCE_TO_INITIAL_POSITION_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("DISTANCE_TO_INITIAL_POSITION_CONSTRAINT", 12);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes EFFECT_EVENT_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("EFFECT_EVENT_CONSTRAINT", 13);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes ENCHANTING_INGREDIENT_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("ENCHANTING_INGREDIENT_CONSTRAINT", 14);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes EVENT_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("EVENT_CONSTRAINT", 15);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes HOUSE_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("HOUSE_CONSTRAINT", 16);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes INVENTORY_ITEM_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("INVENTORY_ITEM_CONSTRAINT", 17);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes INVENTORY_ITEM_IN_LAYER_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("INVENTORY_ITEM_IN_LAYER_CONSTRAINT", 18);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes INVENTORY_WEIGHT_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("INVENTORY_WEIGHT_CONSTRAINT", 19);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes OBJECT_STATE_MULTI_VALUE_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("OBJECT_STATE_MULTI_VALUE_CONSTRAINT", 20);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes OBJECT_STATE_SENSOR_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("OBJECT_STATE_SENSOR_CONSTRAINT", 21);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes OBJECT_STATE_VALUE_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("OBJECT_STATE_VALUE_CONSTRAINT", 22);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes OBJECT_VELOCITY_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("OBJECT_VELOCITY_CONSTRAINT", 23);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes PERFORMING_TIMER_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("PERFORMING_TIMER_CONSTRAINT", 24);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes RESOURCE_COMBINATION_QUANTITY_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("RESOURCE_COMBINATION_QUANTITY_CONSTRAINT", 25);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes RESOURCE_FUNCTION_QUANTITY_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("RESOURCE_FUNCTION_QUANTITY_CONSTRAINT", 26);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes RESOURCE_QUANTITY_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("RESOURCE_QUANTITY_CONSTRAINT", 27);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes SKILL_FUNCTION_CHECK_EVENT_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("SKILL_FUNCTION_CHECK_EVENT_CONSTRAINT", 28);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes SKILL_LEVEL_FUNCTION_VALUE_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("SKILL_LEVEL_FUNCTION_VALUE_CONSTRAINT", 29);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes SKILL_LEVEL_VALUE_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("SKILL_LEVEL_VALUE_CONSTRAINT", 30);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes SKILL_START_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("SKILL_START_CONSTRAINT", 31);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes SPECIAL_CHECK_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("SPECIAL_CHECK_CONSTRAINT", 32);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes STAMINA_CONSUME_PERFORMING_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("STAMINA_CONSUME_PERFORMING_CONSTRAINT", 33);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes TARGETING_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("TARGETING_CONSTRAINT", 34);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes TARGETING_DISTANCE_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("TARGETING_DISTANCE_CONSTRAINT", 35);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes TRADE_ROUTE_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("TRADE_ROUTE_CONSTRAINT", 36);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes UNSPAWNABLE_CLIENT_CHECK_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("UNSPAWNABLE_CLIENT_CHECK_CONSTRAINT", 37);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes UNSPAWNABLE_SENSOR_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("UNSPAWNABLE_SENSOR_CONSTRAINT", 38);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes WATER_CONTACT_MODE_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("WATER_CONTACT_MODE_CONSTRAINT", 39);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes TIME_AFTER_LAST_SUCCESS = new SFConstraintConstants$ConstraintTypes("TIME_AFTER_LAST_SUCCESS", 40);
    public static final /* enum */ SFConstraintConstants$ConstraintTypes CARRYING_OBELISK_CONSTRAINT = new SFConstraintConstants$ConstraintTypes("CARRYING_OBELISK_CONSTRAINT", 41);
    private static final /* synthetic */ SFConstraintConstants$ConstraintTypes[] hcp;

    public static SFConstraintConstants$ConstraintTypes[] values() {
        return (SFConstraintConstants$ConstraintTypes[])hcp.clone();
    }

    public static SFConstraintConstants$ConstraintTypes valueOf(String string) {
        return Enum.valueOf(SFConstraintConstants$ConstraintTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFConstraintConstants$ConstraintTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFConstraintConstants$ConstraintTypes getConstraintType(String string) {
        if (string == null) {
            nhv.aav(5, "ConstraintTypes", "getConstraintType() ConstraintName is null.");
            return null;
        }
        SFConstraintConstants$ConstraintTypes[] sFConstraintConstants$ConstraintTypesArray = SFConstraintConstants$ConstraintTypes.values();
        int n = sFConstraintConstants$ConstraintTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFConstraintConstants$ConstraintTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFConstraintConstants$ConstraintTypesArray[i];
        }
        nhv.aav(5, "ConstraintTypes", "getConstraintType() ConstraintName '" + string + "' is invalid.");
        return null;
    }

    public static boolean isPreventPerformingStateCheck(SFConstraintConstants$ConstraintTypes sFConstraintConstants$ConstraintTypes) {
        if (sFConstraintConstants$ConstraintTypes == null) {
            nhv.aav(5, "ConstraintTypes", "isPreventPerformingStateCheck() ConstraintType is null.");
            return true;
        }
        switch (sFConstraintConstants$ConstraintTypes.ordinal()) {
            case 18: 
            case 23: 
            case 34: 
            case 35: {
                return false;
            }
        }
        return true;
    }

    public static boolean isSupportInvertingCheck(SFConstraintConstants$ConstraintTypes sFConstraintConstants$ConstraintTypes) {
        switch (sFConstraintConstants$ConstraintTypes.ordinal()) {
            case 22: 
            case 27: {
                return true;
            }
        }
        return false;
    }

    public static boolean isSupportPerformingCheck(SFConstraintConstants$ConstraintTypes sFConstraintConstants$ConstraintTypes) {
        switch (sFConstraintConstants$ConstraintTypes.ordinal()) {
            case 9: {
                return false;
            }
        }
        return true;
    }

    private static /* synthetic */ SFConstraintConstants$ConstraintTypes[] cex() {
        return new SFConstraintConstants$ConstraintTypes[]{ALIGNMENT_CONSTRAINT, ATTRIBUTE_BOOLEAN_VALUE_CONSTRAINT, ATTRIBUTE_FUNCTION_VALUE_CONSTRAINT, ATTRIBUTE_MODIFICATION_CONSTRAINT, ATTRIBUTE_MOVEMENT_CONSTRAINT, ATTRIBUTE_PERFORMING_CONSTRAINT, ATTRIBUTE_VALUE_CONSTRAINT, CONQUEST_CONSTRAINT, CRAFTING_INGREDIENT_CONSTRAINT, CRAFTING_REQUIREMENT_CONSTRAINT, DISTANCE_TO_POSITION_CONSTRAINT, DISTANCE_TO_WORKSTATION_CONSTRAINT, DISTANCE_TO_INITIAL_POSITION_CONSTRAINT, EFFECT_EVENT_CONSTRAINT, ENCHANTING_INGREDIENT_CONSTRAINT, EVENT_CONSTRAINT, HOUSE_CONSTRAINT, INVENTORY_ITEM_CONSTRAINT, INVENTORY_ITEM_IN_LAYER_CONSTRAINT, INVENTORY_WEIGHT_CONSTRAINT, OBJECT_STATE_MULTI_VALUE_CONSTRAINT, OBJECT_STATE_SENSOR_CONSTRAINT, OBJECT_STATE_VALUE_CONSTRAINT, OBJECT_VELOCITY_CONSTRAINT, PERFORMING_TIMER_CONSTRAINT, RESOURCE_COMBINATION_QUANTITY_CONSTRAINT, RESOURCE_FUNCTION_QUANTITY_CONSTRAINT, RESOURCE_QUANTITY_CONSTRAINT, SKILL_FUNCTION_CHECK_EVENT_CONSTRAINT, SKILL_LEVEL_FUNCTION_VALUE_CONSTRAINT, SKILL_LEVEL_VALUE_CONSTRAINT, SKILL_START_CONSTRAINT, SPECIAL_CHECK_CONSTRAINT, STAMINA_CONSUME_PERFORMING_CONSTRAINT, TARGETING_CONSTRAINT, TARGETING_DISTANCE_CONSTRAINT, TRADE_ROUTE_CONSTRAINT, UNSPAWNABLE_CLIENT_CHECK_CONSTRAINT, UNSPAWNABLE_SENSOR_CONSTRAINT, WATER_CONTACT_MODE_CONSTRAINT, TIME_AFTER_LAST_SUCCESS, CARRYING_OBELISK_CONSTRAINT};
    }

    static {
        hcp = SFConstraintConstants$ConstraintTypes.cex();
    }
}

