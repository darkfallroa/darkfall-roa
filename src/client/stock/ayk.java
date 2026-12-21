// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$LockConfigTypes;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ItemStateTypes;

class ayk {
    static final /* synthetic */ int[] heh;
    static final /* synthetic */ int[] hei;

    static {
        hei = new int[SFInventoryConstants$ItemStateTypes.values().length];
        try {
            ayk.hei[SFInventoryConstants$ItemStateTypes.ITEM_ATTACHED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ayk.hei[SFInventoryConstants$ItemStateTypes.ITEM_DETACHED.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ayk.hei[SFInventoryConstants$ItemStateTypes.ITEM_UNSHEATHED.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        heh = new int[SFConstraintConstants$LockConfigTypes.values().length];
        try {
            ayk.heh[SFConstraintConstants$LockConfigTypes.DO_NOT_LOCK_ITEMS.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ayk.heh[SFConstraintConstants$LockConfigTypes.LOCK_ITEMS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ayk.heh[SFConstraintConstants$LockConfigTypes.LOCK_ITEMS_FOR_CONSUME.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

