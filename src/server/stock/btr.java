// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ActiveDirectionTypes;

class btr {
    static final /* synthetic */ int[] cQq;
    static final /* synthetic */ int[] cQr;

    static {
        cQr = new int[SFObjectStateConstants$ActiveDirectionTypes.values().length];
        try {
            btr.cQr[SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            btr.cQr[SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD_AND_LEFT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            btr.cQr[SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD_AND_RIGHT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            btr.cQr[SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            btr.cQr[SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_LEFT.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            btr.cQr[SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_RIGHT.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        cQq = new int[SFInventoryConstants$WeaponTypes.values().length];
        try {
            btr.cQq[SFInventoryConstants$WeaponTypes.AXE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            btr.cQq[SFInventoryConstants$WeaponTypes.BOW.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            btr.cQq[SFInventoryConstants$WeaponTypes.CLUB.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            btr.cQq[SFInventoryConstants$WeaponTypes.KNIVES.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            btr.cQq[SFInventoryConstants$WeaponTypes.SITHRA.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            btr.cQq[SFInventoryConstants$WeaponTypes.SWORD.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            btr.cQq[SFInventoryConstants$WeaponTypes.THROWABLE_WEAPON.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            btr.cQq[SFInventoryConstants$WeaponTypes.GREATAXE.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            btr.cQq[SFInventoryConstants$WeaponTypes.GREATCLUB.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            btr.cQq[SFInventoryConstants$WeaponTypes.GREATSWORD.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            btr.cQq[SFInventoryConstants$WeaponTypes.NATURAL_BOW.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            btr.cQq[SFInventoryConstants$WeaponTypes.NATURAL_MAGIC_STAFF.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            btr.cQq[SFInventoryConstants$WeaponTypes.NATURAL_MELEE.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            btr.cQq[SFInventoryConstants$WeaponTypes.SIEGE_WEAPON.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            btr.cQq[SFInventoryConstants$WeaponTypes.POLEARM.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            btr.cQq[SFInventoryConstants$WeaponTypes.MAGIC_STAFF.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            btr.cQq[SFInventoryConstants$WeaponTypes.TOOL.ordinal()] = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

