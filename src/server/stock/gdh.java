// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gamelogic.framework.object.physicalobject.creature.player.SFFirstPersonViewManager$FirstPersonModes;

class gdh {
    static final /* synthetic */ int[] cQq;
    static final /* synthetic */ int[] hfE;

    static {
        hfE = new int[SFFirstPersonViewManager$FirstPersonModes.values().length];
        try {
            gdh.hfE[SFFirstPersonViewManager$FirstPersonModes.FP_MODE_BOW.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gdh.hfE[SFFirstPersonViewManager$FirstPersonModes.FP_MODE_GRENADE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gdh.hfE[SFFirstPersonViewManager$FirstPersonModes.FP_MODE_MAGIC.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gdh.hfE[SFFirstPersonViewManager$FirstPersonModes.FP_MODE_INACTIVE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gdh.hfE[SFFirstPersonViewManager$FirstPersonModes.FP_MODE_UNARMED.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        cQq = new int[SFInventoryConstants$WeaponTypes.values().length];
        try {
            gdh.cQq[SFInventoryConstants$WeaponTypes.MAGIC_STAFF.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gdh.cQq[SFInventoryConstants$WeaponTypes.BOW.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gdh.cQq[SFInventoryConstants$WeaponTypes.THROWABLE_WEAPON.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gdh.cQq[SFInventoryConstants$WeaponTypes.NATURAL_BOW.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gdh.cQq[SFInventoryConstants$WeaponTypes.NATURAL_MAGIC_STAFF.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gdh.cQq[SFInventoryConstants$WeaponTypes.NATURAL_MELEE.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

