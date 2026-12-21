// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$LockConfigTypes;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ItemStateTypes;

class ghk {
    static final /* synthetic */ int[] gVX;
    static final /* synthetic */ int[] gVY;

    static {
        gVY = new int[SFInventoryConstants$ItemStateTypes.values().length];
        try {
            ghk.gVY[SFInventoryConstants$ItemStateTypes.ITEM_ATTACHED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ghk.gVY[SFInventoryConstants$ItemStateTypes.ITEM_DETACHED.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ghk.gVY[SFInventoryConstants$ItemStateTypes.ITEM_UNSHEATHED.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        gVX = new int[SFConstraintConstants$LockConfigTypes.values().length];
        try {
            ghk.gVX[SFConstraintConstants$LockConfigTypes.DO_NOT_LOCK_ITEMS.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ghk.gVX[SFConstraintConstants$LockConfigTypes.LOCK_ITEMS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ghk.gVX[SFConstraintConstants$LockConfigTypes.LOCK_ITEMS_FOR_CONSUME.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

