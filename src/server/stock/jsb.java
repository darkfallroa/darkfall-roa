// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;

public class jsb {
    public static final /* synthetic */ int[] eIj;
    public static final /* synthetic */ int[] cQq;

    static {
        cQq = new int[SFInventoryConstants$WeaponTypes.values().length];
        try {
            jsb.cQq[SFInventoryConstants$WeaponTypes.AXE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.cQq[SFInventoryConstants$WeaponTypes.CLUB.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.cQq[SFInventoryConstants$WeaponTypes.SITHRA.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.cQq[SFInventoryConstants$WeaponTypes.SWORD.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.cQq[SFInventoryConstants$WeaponTypes.GREATAXE.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.cQq[SFInventoryConstants$WeaponTypes.GREATCLUB.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.cQq[SFInventoryConstants$WeaponTypes.GREATSWORD.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.cQq[SFInventoryConstants$WeaponTypes.KNIVES.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.cQq[SFInventoryConstants$WeaponTypes.NATURAL_MELEE.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.cQq[SFInventoryConstants$WeaponTypes.POLEARM.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.cQq[SFInventoryConstants$WeaponTypes.SIEGE_WEAPON.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.cQq[SFInventoryConstants$WeaponTypes.NATURAL_BOW.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.cQq[SFInventoryConstants$WeaponTypes.NATURAL_MAGIC_STAFF.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.cQq[SFInventoryConstants$WeaponTypes.THROWABLE_WEAPON.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.cQq[SFInventoryConstants$WeaponTypes.TOOL.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.cQq[SFInventoryConstants$WeaponTypes.BOW.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        eIj = new int[SFInventoryConstants$InventoryType.values().length];
        try {
            jsb.eIj[SFInventoryConstants$InventoryType.INVENTORY_BACKPACK.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.eIj[SFInventoryConstants$InventoryType.INVENTORY_BANK.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.eIj[SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.eIj[SFInventoryConstants$InventoryType.INVENTORY_LOOT_MONSTER.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.eIj[SFInventoryConstants$InventoryType.INVENTORY_LOOT_PLAYER.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.eIj[SFInventoryConstants$InventoryType.INVENTORY_PLAYER_HOUSE_BANK.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.eIj[SFInventoryConstants$InventoryType.INVENTORY_PLAYER_PERSONAL_STRONG_BOX.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.eIj[SFInventoryConstants$InventoryType.INVENTORY_PLAYER_PARTY_STRONG_BOX.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.eIj[SFInventoryConstants$InventoryType.INVENTORY_PLAYER_CLAN_STRONG_BOX.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.eIj[SFInventoryConstants$InventoryType.INVENTORY_PLAYER_SHIP_STRONG_BOX.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.eIj[SFInventoryConstants$InventoryType.INVENTORY_PLAYER_SHIP_CLAN_STRONG_BOX.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.eIj[SFInventoryConstants$InventoryType.INVENTORY_PLAYER_SHIP_FISH_BOX.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.eIj[SFInventoryConstants$InventoryType.INVENTORY_PLAYER_LOOTABLE_PERSONAL_STRONG_BOX.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.eIj[SFInventoryConstants$InventoryType.INVENTORY_PLAYER_LOOTABLE_PARTY_STRONG_BOX.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.eIj[SFInventoryConstants$InventoryType.INVENTORY_PLAYER_LOOTABLE_CLAN_STRONG_BOX.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.eIj[SFInventoryConstants$InventoryType.INVENTORY_PLAYER_LOOTABLE_SHIP_STRONG_BOX.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.eIj[SFInventoryConstants$InventoryType.INVENTORY_PLAYER_LOOTABLE_SHIP_CLAN_STRONG_BOX.ordinal()] = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.eIj[SFInventoryConstants$InventoryType.INVENTORY_SHIP_FLOATING_STRONG_BOX.ordinal()] = 18;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.eIj[SFInventoryConstants$InventoryType.INVENTORY_TRADING_OTHER.ordinal()] = 19;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.eIj[SFInventoryConstants$InventoryType.INVENTORY_TRADING_OWN.ordinal()] = 20;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.eIj[SFInventoryConstants$InventoryType.INVENTORY_VENDOR.ordinal()] = 21;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.eIj[SFInventoryConstants$InventoryType.INVENTORY_WOODENCRATE.ordinal()] = 22;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.eIj[SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_ENCHANTMENT.ordinal()] = 23;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.eIj[SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_EXCHANGE.ordinal()] = 24;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.eIj[SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_GENERIC.ordinal()] = 25;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.eIj[SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_PAPERDOLL.ordinal()] = 26;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsb.eIj[SFInventoryConstants$InventoryType.INVENTORY_NONE.ordinal()] = 27;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

