// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;

public class hry {
    public static final /* synthetic */ int[] cHq;

    static {
        cHq = new int[SFConstraintConstants$ConstraintTypes.values().length];
        try {
            hry.cHq[SFConstraintConstants$ConstraintTypes.INVENTORY_ITEM_IN_LAYER_CONSTRAINT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hry.cHq[SFConstraintConstants$ConstraintTypes.OBJECT_VELOCITY_CONSTRAINT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hry.cHq[SFConstraintConstants$ConstraintTypes.TARGETING_CONSTRAINT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hry.cHq[SFConstraintConstants$ConstraintTypes.TARGETING_DISTANCE_CONSTRAINT.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hry.cHq[SFConstraintConstants$ConstraintTypes.OBJECT_STATE_VALUE_CONSTRAINT.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hry.cHq[SFConstraintConstants$ConstraintTypes.RESOURCE_QUANTITY_CONSTRAINT.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hry.cHq[SFConstraintConstants$ConstraintTypes.CRAFTING_REQUIREMENT_CONSTRAINT.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

