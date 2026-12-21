// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;

public class dxq {
    public static final /* synthetic */ int[] dJl;
    static final /* synthetic */ int[] cQq;

    static {
        cQq = new int[SFInventoryConstants$WeaponTypes.values().length];
        try {
            dxq.cQq[SFInventoryConstants$WeaponTypes.AXE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.cQq[SFInventoryConstants$WeaponTypes.CLUB.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.cQq[SFInventoryConstants$WeaponTypes.SITHRA.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.cQq[SFInventoryConstants$WeaponTypes.SWORD.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.cQq[SFInventoryConstants$WeaponTypes.BOW.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.cQq[SFInventoryConstants$WeaponTypes.GREATAXE.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.cQq[SFInventoryConstants$WeaponTypes.GREATCLUB.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.cQq[SFInventoryConstants$WeaponTypes.GREATSWORD.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.cQq[SFInventoryConstants$WeaponTypes.SIEGE_WEAPON.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.cQq[SFInventoryConstants$WeaponTypes.KNIVES.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.cQq[SFInventoryConstants$WeaponTypes.MAGIC_STAFF.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.cQq[SFInventoryConstants$WeaponTypes.NATURAL_BOW.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.cQq[SFInventoryConstants$WeaponTypes.NATURAL_MAGIC_STAFF.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.cQq[SFInventoryConstants$WeaponTypes.NATURAL_MELEE.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.cQq[SFInventoryConstants$WeaponTypes.POLEARM.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.cQq[SFInventoryConstants$WeaponTypes.THROWABLE_WEAPON.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        dJl = new int[SFPaperdollConstants$LayerTypes.values().length];
        try {
            dxq.dJl[SFPaperdollConstants$LayerTypes.LAYER_ARMS.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.dJl[SFPaperdollConstants$LayerTypes.LAYER_CAPE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.dJl[SFPaperdollConstants$LayerTypes.LAYER_ELBOW.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.dJl[SFPaperdollConstants$LayerTypes.LAYER_GIRDLE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.dJl[SFPaperdollConstants$LayerTypes.LAYER_GLOVES.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.dJl[SFPaperdollConstants$LayerTypes.LAYER_GREAVES.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.dJl[SFPaperdollConstants$LayerTypes.LAYER_HELMET.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.dJl[SFPaperdollConstants$LayerTypes.LAYER_PANTS.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.dJl[SFPaperdollConstants$LayerTypes.LAYER_PANTSARMOR.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.dJl[SFPaperdollConstants$LayerTypes.LAYER_ROBE.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.dJl[SFPaperdollConstants$LayerTypes.LAYER_SHIRT.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.dJl[SFPaperdollConstants$LayerTypes.LAYER_SHOES.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.dJl[SFPaperdollConstants$LayerTypes.LAYER_SHOULDERS.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.dJl[SFPaperdollConstants$LayerTypes.LAYER_TORSO.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.dJl[SFPaperdollConstants$LayerTypes.LAYER_NONE.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.dJl[SFPaperdollConstants$LayerTypes.LAYER_AMMUNITION.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.dJl[SFPaperdollConstants$LayerTypes.LAYER_NECK.ordinal()] = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.dJl[SFPaperdollConstants$LayerTypes.LAYER_RIGHT_EAR.ordinal()] = 18;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.dJl[SFPaperdollConstants$LayerTypes.LAYER_RINGS.ordinal()] = 19;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.dJl[SFPaperdollConstants$LayerTypes.LAYER_SHIELD.ordinal()] = 20;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.dJl[SFPaperdollConstants$LayerTypes.LAYER_WEAPON.ordinal()] = 21;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.dJl[SFPaperdollConstants$LayerTypes.LAYER_BEARD.ordinal()] = 22;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.dJl[SFPaperdollConstants$LayerTypes.LAYER_EAR.ordinal()] = 23;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.dJl[SFPaperdollConstants$LayerTypes.LAYER_HAIR.ordinal()] = 24;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.dJl[SFPaperdollConstants$LayerTypes.LAYER_MUSTACHE.ordinal()] = 25;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxq.dJl[SFPaperdollConstants$LayerTypes.LAYER_TUSK.ordinal()] = 26;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

