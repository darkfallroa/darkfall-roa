// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;

class lyh {
    static final /* synthetic */ int[] bimo;

    static {
        bimo = new int[SFConstraintConstants$ConstraintTypes.values().length];
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.ALIGNMENT_CONSTRAINT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.ATTRIBUTE_BOOLEAN_VALUE_CONSTRAINT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.ATTRIBUTE_FUNCTION_VALUE_CONSTRAINT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.ATTRIBUTE_MODIFICATION_CONSTRAINT.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.ATTRIBUTE_MOVEMENT_CONSTRAINT.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.ATTRIBUTE_PERFORMING_CONSTRAINT.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.ATTRIBUTE_VALUE_CONSTRAINT.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.CONQUEST_CONSTRAINT.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.CRAFTING_INGREDIENT_CONSTRAINT.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.CRAFTING_REQUIREMENT_CONSTRAINT.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.DISTANCE_TO_POSITION_CONSTRAINT.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.DISTANCE_TO_INITIAL_POSITION_CONSTRAINT.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.DISTANCE_TO_WORKSTATION_CONSTRAINT.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.EFFECT_EVENT_CONSTRAINT.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.ENCHANTING_INGREDIENT_CONSTRAINT.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.EVENT_CONSTRAINT.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.HOUSE_CONSTRAINT.ordinal()] = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.INVENTORY_ITEM_CONSTRAINT.ordinal()] = 18;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.INVENTORY_ITEM_IN_LAYER_CONSTRAINT.ordinal()] = 19;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.INVENTORY_WEIGHT_CONSTRAINT.ordinal()] = 20;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.OBJECT_STATE_MULTI_VALUE_CONSTRAINT.ordinal()] = 21;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.OBJECT_STATE_SENSOR_CONSTRAINT.ordinal()] = 22;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.OBJECT_STATE_VALUE_CONSTRAINT.ordinal()] = 23;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.OBJECT_VELOCITY_CONSTRAINT.ordinal()] = 24;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.PERFORMING_TIMER_CONSTRAINT.ordinal()] = 25;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.RESOURCE_COMBINATION_QUANTITY_CONSTRAINT.ordinal()] = 26;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.RESOURCE_FUNCTION_QUANTITY_CONSTRAINT.ordinal()] = 27;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.RESOURCE_QUANTITY_CONSTRAINT.ordinal()] = 28;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.SKILL_FUNCTION_CHECK_EVENT_CONSTRAINT.ordinal()] = 29;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.SKILL_LEVEL_FUNCTION_VALUE_CONSTRAINT.ordinal()] = 30;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.SKILL_LEVEL_VALUE_CONSTRAINT.ordinal()] = 31;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.SKILL_START_CONSTRAINT.ordinal()] = 32;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.SPECIAL_CHECK_CONSTRAINT.ordinal()] = 33;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.STAMINA_CONSUME_PERFORMING_CONSTRAINT.ordinal()] = 34;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.TARGETING_CONSTRAINT.ordinal()] = 35;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.TARGETING_DISTANCE_CONSTRAINT.ordinal()] = 36;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.TRADE_ROUTE_CONSTRAINT.ordinal()] = 37;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.CARRYING_OBELISK_CONSTRAINT.ordinal()] = 38;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.UNSPAWNABLE_CLIENT_CHECK_CONSTRAINT.ordinal()] = 39;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.UNSPAWNABLE_SENSOR_CONSTRAINT.ordinal()] = 40;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.WATER_CONTACT_MODE_CONSTRAINT.ordinal()] = 41;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyh.bimo[SFConstraintConstants$ConstraintTypes.TIME_AFTER_LAST_SUCCESS.ordinal()] = 42;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

