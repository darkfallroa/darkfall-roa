// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ActiveDirectionTypes;

class cmh {
    static final /* synthetic */ int[] qed;
    static final /* synthetic */ int[] qee;

    static {
        qee = new int[SFObjectStateConstants$ActiveDirectionTypes.values().length];
        try {
            cmh.qee[SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cmh.qee[SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD_AND_LEFT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cmh.qee[SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD_AND_RIGHT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cmh.qee[SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cmh.qee[SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_LEFT.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cmh.qee[SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_RIGHT.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        qed = new int[SFInventoryConstants$WeaponTypes.values().length];
        try {
            cmh.qed[SFInventoryConstants$WeaponTypes.AXE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cmh.qed[SFInventoryConstants$WeaponTypes.BOW.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cmh.qed[SFInventoryConstants$WeaponTypes.CLUB.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cmh.qed[SFInventoryConstants$WeaponTypes.KNIVES.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cmh.qed[SFInventoryConstants$WeaponTypes.SITHRA.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cmh.qed[SFInventoryConstants$WeaponTypes.SWORD.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cmh.qed[SFInventoryConstants$WeaponTypes.THROWABLE_WEAPON.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cmh.qed[SFInventoryConstants$WeaponTypes.GREATAXE.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cmh.qed[SFInventoryConstants$WeaponTypes.GREATCLUB.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cmh.qed[SFInventoryConstants$WeaponTypes.GREATSWORD.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cmh.qed[SFInventoryConstants$WeaponTypes.NATURAL_BOW.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cmh.qed[SFInventoryConstants$WeaponTypes.NATURAL_MAGIC_STAFF.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cmh.qed[SFInventoryConstants$WeaponTypes.NATURAL_MELEE.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cmh.qed[SFInventoryConstants$WeaponTypes.SIEGE_WEAPON.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cmh.qed[SFInventoryConstants$WeaponTypes.POLEARM.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cmh.qed[SFInventoryConstants$WeaponTypes.MAGIC_STAFF.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cmh.qed[SFInventoryConstants$WeaponTypes.TOOL.ordinal()] = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

