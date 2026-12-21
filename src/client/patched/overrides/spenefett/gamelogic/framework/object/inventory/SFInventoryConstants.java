// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.inventory;

import java.util.EnumMap;
import java.util.Map;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.components.SFComponentInventory;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

/*
 * Exception performing whole class analysis ignored.
 */
public class SFInventoryConstants {
    private static final Map oip = new EnumMap(InventoryType.class);
    public static final int oiq = 5;
    public static final int oir = 5;
    public static final double ois = 200.0;
    public static final double oit = 0.75;
    private static double oiu = Double.NEGATIVE_INFINITY;
    public static final String oiv = "SFInventoryPlayerServer";
    public static final String oiw = "SFInventoryStorageServer";
    private static final String[] oix = new String[]{"SFInventoryPlayerServer", "SFInventoryStorageServer"};
    public static final int oiy = 1;
    public static final int oiz = 2;
    public static final int oja = 4;
    public static final int ojb = 8;
    public static final int ojc = 16;
    public static final int ojd = 32;
    public static final int oje = 64;
    public static final int ojf = 1;
    public static final int ojg = 2;
    public static final int ojh = 3;
    public static final int oji = 4;
    public static final int ojj = 5;
    public static final int ojk = 6;
    public static final int ojl = 7;
    public static final int ojm = 8;
    public static final int ojn = 9;
    public static final int ojo = 10;
    public static final int ojp = 11;
    public static final int ojq = 12;
    public static final int ojr = 13;
    public static final int ojs = 14;
    public static final int ojt = 15;
    public static final int oju = 16;
    public static final int ojv = 17;
    public static final int ojw = 18;
    public static final int ojx = 19;
    public static final int ojy = 20;
    public static final int ojz = 21;
    public static final int oka = 22;
    public static final int okb = 23;
    public static final int okc = 24;
    public static final int okd = 25;
    public static final int oke = 26;
    public static final int okf = 27;
    public static final int okg = 28;
    public static final int okh = 29;
    public static final int oki = 30;
    public static final int okj = 31;
    public static final int okk = 32;
    public static final int okl = 33;
    public static final int okm = 34;
    public static final int okn = 35;
    public static final int oko = 36;
    public static final int okp = 37;
    public static final int okq = 38;
    public static final int okr = 39;
    public static final int oks = 40;
    public static final int okt = 41;
    public static final int oku = 42;
    public static final int okv = 43;
    public static final int okw = 44;
    public static final int okx = 45;
    public static final int oky = 46;
    public static final int okz = 47;
    public static final int ola = 48;
    public static final int olb = 49;
    public static final int olc = 50;
    public static final int old = 51;
    public static final int ole = 52;
    public static final int olf = 53;
    public static final int olg = 54;
    public static final int olh = 55;
    private static final String[] oli = new String[]{"Undefined NPC", "NPC None", "NPC Arcanist", "NPC Baker 01", "NPC Baker 02", "NPC Butcher 01", "NPC Butcher 02", "NPC Blacksmith", "NPC Gemcutter", "NPC Herbalist", "NPC Innkeeper", "NPC Shipwright", "NPC Shopkeeper", "NPC Stable Master", "NPC Thaumaturgist", "NPC Workshop", "NPC Mage Trainer", "NPC Melee Trainer", "NPC Ranged Trainer", "NPC Rogue Trainer", "NPC Fighter's Guild Representative", "NPC Healer", "NPC Librarian", "NPC Mage Guild Representative", "NPC Pedestrian Female", "NPC Pedestrian Male", "NPC Guard Archer", "NPC Guard Elite", "NPC Guard Private", "NPC Guard Sergeant", "NPC Guard Lieutenant", "NPC Captain", "NPC Citizent", "NPC Councilman", "NPC General", "NPC Guildmaster", "NPC High Priest", "NPC Merchant", "NPC Noble", "NPC Army Officer 01", "NPC Army Officer 02", "NPC Robe Wearing 01", "NPC Robe Wearing 02", "NPC Citizen 01", "NPC Citizen 02", "NPC Shopkeeper 01", "NPC Shopkeeper 02", "NPC Shopkeeper 03", "NPC Mage Guild 01", "NPC Mage Guild 02", "NPC Fighter Guild 01", "NPC Fighter Guild 02", "NPC Blacksmith 01", "NPC Blacksmith 02", "NCP TradingRoute 01", "NPC Player House Vendor 01", "NPC Agent Robes"};
    private static Map olj = ner.rzk();
    static SFListItemTree ResourceTree = SFGamelogicInfo.sby();
    public static final double olk = 5.0;
    public static final double oll = 2.5;
    public static final double olm = 20.0;
    public static final double oln = 20.0;
    public static final double olo = 0.75;
    public static final double olp = 3.5;
    public static final double olq = 10.0;
    public static final double olr = 7.5;
    public static final double ols = 3.0;
    public static final double olt = 1.0;
    public static final double olu = 0.5;
    public static final double olv = 1.0;
    public static final int olw = 25;
    public static final int olx = 100;
    public static final double oly = 600.0;
    public static final double olz = 0.1;
    public static final double oma = 0.5;
    public static final boolean omb = false;
    public static final double omc = 1.0;
    public static final double omd = 0.75;
    public static final double ome = 300.0;
    public static float omf = 300.0f;
    public static final int omg = 500;
    public static final int omh = 1000000000;
    public static final float omi = 1.0f;
    public static final int omj = 6;
    public static final int omk = 5;
    public static final int oml = 999;
    public static int omm = 2000;
    public static int omn = 2000;
    public static final int omo = 100;
    public static final int omp = 20;
    public static final float omq = 0.5f;
    public static final float omr = 0.025f;
    public static final float oms = 77.0f;
    public static final float omt = 55.0f;
    public static final float omu = 0.35f;
    public static final int omv = 1;
    public static final int omw = 4;
    public static final int omx = 100;
    private static Map omy = ner.rzk();
    private static SFInventoryConstants omz = new SFInventoryConstants();

    public static boolean aaa(InventoryType inventoryType, InventoryType inventoryType2, InventoryType inventoryType3, InventoryType inventoryType4, boolean bl, int n, SFAttributeTypes.DropTypes dropTypes) {
        if (inventoryType == null) {
            nhv.aav((int)5, (String)"SFInventoryConstants", (String)"canMoveItem() FromRootInventoryType is null.");
            return false;
        }
        if (inventoryType2 == null) {
            nhv.aav((int)5, (String)"SFInventoryConstants", (String)"canMoveItem() FromInventoryType is null.");
            return false;
        }
        if (inventoryType3 == null) {
            nhv.aav((int)5, (String)"SFInventoryConstants", (String)"canMoveItem() ToRootInventoryType is null.");
            return false;
        }
        if (inventoryType4 == null) {
            nhv.aav((int)5, (String)"SFInventoryConstants", (String)"canMoveItem() ToInventoryType is null.");
            return false;
        }
        if (n <= 0) {
            nhv.aav((int)5, (String)"SFInventoryConstants", (String)"canMoveItem() ItemResourceType is invalid.");
            return false;
        }
        if (!InventoryType.isValidRootInventoryType((InventoryType)inventoryType)) {
            nhv.aav((int)5, (String)"SFInventoryConstants", (String)("canMoveItem() FromRootInventoryType=" + String.valueOf(inventoryType) + " is not a valid root inventorytype."));
            return false;
        }
        if (!InventoryType.isValidRootInventoryType((InventoryType)inventoryType3)) {
            nhv.aav((int)5, (String)"SFInventoryConstants", (String)("canMoveItem() ToRootInventoryType=" + String.valueOf(inventoryType3) + " is not a valid root inventorytype."));
            return false;
        }
        InventoryType inventoryType5 = InventoryType.aae((InventoryType)inventoryType) ? inventoryType2 : inventoryType;
        InventoryType inventoryType6 = InventoryType.aae((InventoryType)inventoryType3) ? inventoryType4 : inventoryType3;
        cdh[] cdhArray = (cdh[])oip.get(inventoryType5);
        if (cdhArray == null) {
            nhv.aav((int)5, (String)"SFInventoryConstants", (String)("canMoveItem() No rules defined for FromType " + String.valueOf(inventoryType5)));
            return false;
        }
        boolean bl2 = false;
        int n2 = cdhArray.length;
        for (int i = 0; i < n2; ++i) {
            if (cdhArray[i].ons != inventoryType6) continue;
            bl2 = true;
            if (ResourceTree.adz(n, SFResourceConstants.vfy) && (InventoryType.aad((InventoryType)inventoryType3) || inventoryType3.equals((Object)InventoryType.INVENTORY_TRADING_OTHER) || inventoryType3.equals((Object)InventoryType.INVENTORY_TRADING_OWN) || inventoryType3.equals((Object)InventoryType.INVENTORY_OWNED_VENDOR))) {
                bl2 = false;
            } else if (n == SFResourceConstants.ukv && inventoryType3.equals((Object)InventoryType.INVENTORY_BANK) && bl) {
                bl2 = false;
            } else if (n == SFResourceConstants.ukv && inventoryType3.equals((Object)InventoryType.INVENTORY_BANK_EXTENSION) && bl) {
                bl2 = false;
            } else if (!SFGamelogicInfo.sby().adz(n, SFResourceConstants.vaj) && inventoryType6.equals((Object)InventoryType.INVENTORY_CONTAINER_RUNE_BOOK)) {
                bl2 = false;
            } else if (!InventoryType.aae((InventoryType)inventoryType)) {
                bl2 = true;
            } else if (InventoryType.aae((InventoryType)inventoryType3)) {
                bl2 = true;
            } else if (!(!dropTypes.equals((Object)SFAttributeTypes.DropTypes.NO_DROP_NO_TRADE) && !SFResourceConstants.bup((int)n) || SFResourceConstants.erl((int)n) && (inventoryType6.equals((Object)InventoryType.INVENTORY_BANK) || inventoryType6.equals((Object)InventoryType.INVENTORY_BANK_EXTENSION)))) {
                bl2 = false;
            }
            if (inventoryType6 != InventoryType.INVENTORY_CONTAINER_EXCHANGE || SFResourceConstants.brb((int)n) && !dropTypes.equals((Object)SFAttributeTypes.DropTypes.NO_DROP_NO_TRADE)) continue;
            bl2 = false;
        }
        return bl2;
    }

    private void fmw() {
        cdh[] cdhArray = new cdh[]{};
        oip.put(InventoryType.INVENTORY_NONE, cdhArray);
        cdhArray = new cdh[]{new cdh(InventoryType.INVENTORY_NONE), new cdh(InventoryType.INVENTORY_BACKPACK), new cdh(InventoryType.INVENTORY_BANK), new cdh(InventoryType.INVENTORY_BANK_EXTENSION), new cdh(InventoryType.INVENTORY_CLAN_VAULT), new cdh(InventoryType.INVENTORY_CLAN_VAULT2), new cdh(InventoryType.INVENTORY_CLAN_VAULT3), new cdh(InventoryType.INVENTORY_CLAN_VAULT4), new cdh(InventoryType.INVENTORY_CLAN_VAULT5), new cdh(InventoryType.INVENTORY_TRADING_OWN), new cdh(InventoryType.INVENTORY_WOODENCRATE), new cdh(InventoryType.INVENTORY_PLAYER_PERSONAL_STRONG_BOX), new cdh(InventoryType.INVENTORY_PLAYER_PARTY_STRONG_BOX), new cdh(InventoryType.INVENTORY_PLAYER_CLAN_STRONG_BOX), new cdh(InventoryType.INVENTORY_PLAYER_SHIP_STRONG_BOX), new cdh(InventoryType.INVENTORY_PLAYER_SHIP_CLAN_STRONG_BOX), new cdh(InventoryType.INVENTORY_CONTAINER_ENCHANTMENT), new cdh(InventoryType.INVENTORY_CONTAINER_RESEARCH), new cdh(InventoryType.INVENTORY_CONTAINER_EXCHANGE), new cdh(InventoryType.INVENTORY_CONTAINER_GENERIC), new cdh(InventoryType.INVENTORY_CONTAINER_PAPERDOLL), new cdh(InventoryType.INVENTORY_CONTAINER_RUNE_BOOK), new cdh(InventoryType.INVENTORY_LOOT_DROPPED_ITEM)};
        oip.put(InventoryType.INVENTORY_BACKPACK, cdhArray);
        cdhArray = new cdh[]{new cdh(InventoryType.INVENTORY_NONE), new cdh(InventoryType.INVENTORY_BACKPACK)};
        oip.put(InventoryType.INVENTORY_PLAYER_PERSONAL_STRONG_BOX, cdhArray);
        oip.put(InventoryType.INVENTORY_PLAYER_PARTY_STRONG_BOX, cdhArray);
        oip.put(InventoryType.INVENTORY_PLAYER_CLAN_STRONG_BOX, cdhArray);
        oip.put(InventoryType.INVENTORY_PLAYER_SHIP_STRONG_BOX, cdhArray);
        oip.put(InventoryType.INVENTORY_PLAYER_SHIP_CLAN_STRONG_BOX, cdhArray);
        oip.put(InventoryType.INVENTORY_PLAYER_SHIP_FISH_BOX, cdhArray);
        oip.put(InventoryType.INVENTORY_PLAYER_LOOTABLE_PERSONAL_STRONG_BOX, cdhArray);
        oip.put(InventoryType.INVENTORY_PLAYER_LOOTABLE_PARTY_STRONG_BOX, cdhArray);
        oip.put(InventoryType.INVENTORY_PLAYER_LOOTABLE_CLAN_STRONG_BOX, cdhArray);
        oip.put(InventoryType.INVENTORY_PLAYER_LOOTABLE_SHIP_STRONG_BOX, cdhArray);
        oip.put(InventoryType.INVENTORY_PLAYER_LOOTABLE_SHIP_CLAN_STRONG_BOX, cdhArray);
        oip.put(InventoryType.INVENTORY_SHIP_FLOATING_STRONG_BOX, cdhArray);
        cdhArray = new cdh[]{new cdh(InventoryType.INVENTORY_NONE), new cdh(InventoryType.INVENTORY_BACKPACK), new cdh(InventoryType.INVENTORY_BANK), new cdh(InventoryType.INVENTORY_CONTAINER_GENERIC)};
        oip.put(InventoryType.INVENTORY_BANK, cdhArray);
        cdhArray = new cdh[]{new cdh(InventoryType.INVENTORY_NONE), new cdh(InventoryType.INVENTORY_BACKPACK), new cdh(InventoryType.INVENTORY_BANK_EXTENSION), new cdh(InventoryType.INVENTORY_CONTAINER_GENERIC)};
        oip.put(InventoryType.INVENTORY_BANK_EXTENSION, cdhArray);
        cdhArray = new cdh[]{new cdh(InventoryType.INVENTORY_NONE), new cdh(InventoryType.INVENTORY_BACKPACK), new cdh(InventoryType.INVENTORY_CLAN_VAULT), new cdh(InventoryType.INVENTORY_CONTAINER_GENERIC)};
        oip.put(InventoryType.INVENTORY_CLAN_VAULT, cdhArray);
        cdhArray = new cdh[]{new cdh(InventoryType.INVENTORY_NONE), new cdh(InventoryType.INVENTORY_BACKPACK), new cdh(InventoryType.INVENTORY_CLAN_VAULT2), new cdh(InventoryType.INVENTORY_CONTAINER_GENERIC)};
        oip.put(InventoryType.INVENTORY_CLAN_VAULT2, cdhArray);
        cdhArray = new cdh[]{new cdh(InventoryType.INVENTORY_NONE), new cdh(InventoryType.INVENTORY_BACKPACK), new cdh(InventoryType.INVENTORY_CLAN_VAULT3), new cdh(InventoryType.INVENTORY_CONTAINER_GENERIC)};
        oip.put(InventoryType.INVENTORY_CLAN_VAULT3, cdhArray);
        cdhArray = new cdh[]{new cdh(InventoryType.INVENTORY_NONE), new cdh(InventoryType.INVENTORY_BACKPACK), new cdh(InventoryType.INVENTORY_CLAN_VAULT4), new cdh(InventoryType.INVENTORY_CONTAINER_GENERIC)};
        oip.put(InventoryType.INVENTORY_CLAN_VAULT4, cdhArray);
        cdhArray = new cdh[]{new cdh(InventoryType.INVENTORY_NONE), new cdh(InventoryType.INVENTORY_BACKPACK), new cdh(InventoryType.INVENTORY_CLAN_VAULT5), new cdh(InventoryType.INVENTORY_CONTAINER_GENERIC)};
        oip.put(InventoryType.INVENTORY_CLAN_VAULT5, cdhArray);
        cdhArray = new cdh[]{new cdh(InventoryType.INVENTORY_BACKPACK), new cdh(InventoryType.INVENTORY_LOOT_MONSTER), new cdh(InventoryType.INVENTORY_CONTAINER_GENERIC)};
        oip.put(InventoryType.INVENTORY_LOOT_MONSTER, cdhArray);
        cdhArray = new cdh[]{new cdh(InventoryType.INVENTORY_BACKPACK), new cdh(InventoryType.INVENTORY_LOOT_PLAYER), new cdh(InventoryType.INVENTORY_CONTAINER_GENERIC)};
        oip.put(InventoryType.INVENTORY_LOOT_PLAYER, cdhArray);
        cdhArray = new cdh[]{new cdh(InventoryType.INVENTORY_BACKPACK), new cdh(InventoryType.INVENTORY_LOOT_DROPPED_ITEM), new cdh(InventoryType.INVENTORY_CONTAINER_GENERIC)};
        oip.put(InventoryType.INVENTORY_LOOT_DROPPED_ITEM, cdhArray);
        cdhArray = new cdh[]{new cdh(InventoryType.INVENTORY_BACKPACK), new cdh(InventoryType.INVENTORY_CONTAINER_GENERIC)};
        oip.put(InventoryType.INVENTORY_PLAYER_HOUSE_BANK, cdhArray);
        cdhArray = new cdh[]{};
        oip.put(InventoryType.INVENTORY_TRADING_OTHER, cdhArray);
        cdhArray = new cdh[]{new cdh(InventoryType.INVENTORY_NONE), new cdh(InventoryType.INVENTORY_BACKPACK), new cdh(InventoryType.INVENTORY_BANK), new cdh(InventoryType.INVENTORY_BANK_EXTENSION), new cdh(InventoryType.INVENTORY_CLAN_VAULT), new cdh(InventoryType.INVENTORY_CLAN_VAULT2), new cdh(InventoryType.INVENTORY_CLAN_VAULT3), new cdh(InventoryType.INVENTORY_CLAN_VAULT4), new cdh(InventoryType.INVENTORY_CLAN_VAULT5), new cdh(InventoryType.INVENTORY_PLAYER_PERSONAL_STRONG_BOX), new cdh(InventoryType.INVENTORY_PLAYER_PARTY_STRONG_BOX), new cdh(InventoryType.INVENTORY_PLAYER_CLAN_STRONG_BOX), new cdh(InventoryType.INVENTORY_PLAYER_SHIP_STRONG_BOX), new cdh(InventoryType.INVENTORY_PLAYER_SHIP_CLAN_STRONG_BOX), new cdh(InventoryType.INVENTORY_CONTAINER_GENERIC)};
        oip.put(InventoryType.INVENTORY_TRADING_OWN, cdhArray);
        cdhArray = new cdh[]{};
        oip.put(InventoryType.INVENTORY_VENDOR, cdhArray);
        cdhArray = new cdh[]{new cdh(InventoryType.INVENTORY_BACKPACK), new cdh(InventoryType.INVENTORY_WOODENCRATE), new cdh(InventoryType.INVENTORY_CONTAINER_GENERIC)};
        oip.put(InventoryType.INVENTORY_LOOT_PLAYER, cdhArray);
        cdhArray = new cdh[]{new cdh(InventoryType.INVENTORY_NONE), new cdh(InventoryType.INVENTORY_BACKPACK), new cdh(InventoryType.INVENTORY_CONTAINER_ENCHANTMENT), new cdh(InventoryType.INVENTORY_CONTAINER_EXCHANGE), new cdh(InventoryType.INVENTORY_CONTAINER_GENERIC)};
        oip.put(InventoryType.INVENTORY_CONTAINER_ENCHANTMENT, cdhArray);
        cdhArray = new cdh[]{new cdh(InventoryType.INVENTORY_NONE), new cdh(InventoryType.INVENTORY_BACKPACK), new cdh(InventoryType.INVENTORY_CONTAINER_RESEARCH), new cdh(InventoryType.INVENTORY_CONTAINER_EXCHANGE), new cdh(InventoryType.INVENTORY_CONTAINER_GENERIC)};
        oip.put(InventoryType.INVENTORY_CONTAINER_RESEARCH, cdhArray);
        cdhArray = new cdh[]{new cdh(InventoryType.INVENTORY_NONE), new cdh(InventoryType.INVENTORY_BACKPACK), new cdh(InventoryType.INVENTORY_CONTAINER_ENCHANTMENT), new cdh(InventoryType.INVENTORY_CONTAINER_EXCHANGE), new cdh(InventoryType.INVENTORY_CONTAINER_GENERIC)};
        oip.put(InventoryType.INVENTORY_CONTAINER_EXCHANGE, cdhArray);
        cdhArray = new cdh[]{new cdh(InventoryType.INVENTORY_NONE), new cdh(InventoryType.INVENTORY_BACKPACK), new cdh(InventoryType.INVENTORY_BANK), new cdh(InventoryType.INVENTORY_BANK_EXTENSION), new cdh(InventoryType.INVENTORY_CLAN_VAULT), new cdh(InventoryType.INVENTORY_CLAN_VAULT2), new cdh(InventoryType.INVENTORY_CLAN_VAULT3), new cdh(InventoryType.INVENTORY_CLAN_VAULT4), new cdh(InventoryType.INVENTORY_CLAN_VAULT5), new cdh(InventoryType.INVENTORY_TRADING_OWN), new cdh(InventoryType.INVENTORY_WOODENCRATE), new cdh(InventoryType.INVENTORY_PLAYER_PERSONAL_STRONG_BOX), new cdh(InventoryType.INVENTORY_PLAYER_PARTY_STRONG_BOX), new cdh(InventoryType.INVENTORY_PLAYER_CLAN_STRONG_BOX), new cdh(InventoryType.INVENTORY_PLAYER_SHIP_STRONG_BOX), new cdh(InventoryType.INVENTORY_PLAYER_SHIP_CLAN_STRONG_BOX), new cdh(InventoryType.INVENTORY_CONTAINER_ENCHANTMENT), new cdh(InventoryType.INVENTORY_CONTAINER_RESEARCH), new cdh(InventoryType.INVENTORY_CONTAINER_EXCHANGE), new cdh(InventoryType.INVENTORY_CONTAINER_GENERIC), new cdh(InventoryType.INVENTORY_CONTAINER_PAPERDOLL), new cdh(InventoryType.INVENTORY_CONTAINER_RUNE_BOOK), new cdh(InventoryType.INVENTORY_LOOT_DROPPED_ITEM)};
        oip.put(InventoryType.INVENTORY_CONTAINER_GENERIC, cdhArray);
        cdhArray = new cdh[]{new cdh(InventoryType.INVENTORY_NONE), new cdh(InventoryType.INVENTORY_BACKPACK), new cdh(InventoryType.INVENTORY_CONTAINER_GENERIC), new cdh(InventoryType.INVENTORY_CONTAINER_PAPERDOLL)};
        oip.put(InventoryType.INVENTORY_CONTAINER_PAPERDOLL, cdhArray);
        cdhArray = new cdh[]{new cdh(InventoryType.INVENTORY_NONE), new cdh(InventoryType.INVENTORY_BACKPACK), new cdh(InventoryType.INVENTORY_CONTAINER_GENERIC), new cdh(InventoryType.INVENTORY_CONTAINER_RUNE_BOOK)};
        oip.put(InventoryType.INVENTORY_CONTAINER_RUNE_BOOK, cdhArray);
    }

    public static double fmx() {
        return oiu;
    }

    public static void adv(double d) {
        oiu = d;
    }

    public static void akx(boolean bl) {
        if (bl) {
            omn = 750;
            omf = 350.0f;
        } else {
            omn = 2000;
            omf = 400.0f;
        }
    }

    public static boolean aaa(SFComponentInventory sFComponentInventory, SFComponentInventory sFComponentInventory2) {
        InventoryType inventoryType = sFComponentInventory.aqzq.aoma;
        InventoryType inventoryType2 = sFComponentInventory2.aqzq.aoma;
        boolean bl = inventoryType == InventoryType.INVENTORY_CONTAINER_GENERIC || inventoryType == InventoryType.INVENTORY_BACKPACK || inventoryType == InventoryType.INVENTORY_BANK || inventoryType == InventoryType.INVENTORY_BANK_EXTENSION || inventoryType == InventoryType.INVENTORY_PLAYER_PERSONAL_STRONG_BOX || inventoryType == InventoryType.INVENTORY_CLAN_VAULT || inventoryType == InventoryType.INVENTORY_CLAN_VAULT2 || inventoryType == InventoryType.INVENTORY_CLAN_VAULT3 || inventoryType == InventoryType.INVENTORY_CLAN_VAULT4 || inventoryType == InventoryType.INVENTORY_CLAN_VAULT5 || inventoryType == InventoryType.INVENTORY_PLAYER_PARTY_STRONG_BOX || inventoryType == InventoryType.INVENTORY_PLAYER_CLAN_STRONG_BOX || inventoryType == InventoryType.INVENTORY_PLAYER_SHIP_STRONG_BOX || inventoryType == InventoryType.INVENTORY_PLAYER_SHIP_CLAN_STRONG_BOX || inventoryType == InventoryType.INVENTORY_PLAYER_LOOTABLE_PERSONAL_STRONG_BOX || inventoryType == InventoryType.INVENTORY_PLAYER_LOOTABLE_PARTY_STRONG_BOX || inventoryType == InventoryType.INVENTORY_PLAYER_LOOTABLE_CLAN_STRONG_BOX || inventoryType == InventoryType.INVENTORY_PLAYER_LOOTABLE_SHIP_STRONG_BOX || inventoryType == InventoryType.INVENTORY_PLAYER_LOOTABLE_SHIP_CLAN_STRONG_BOX || inventoryType == InventoryType.INVENTORY_TRADING_OTHER || inventoryType == InventoryType.INVENTORY_TRADING_OWN || inventoryType == InventoryType.INVENTORY_CONTAINER_EXCHANGE;
        boolean bl2 = inventoryType2 == InventoryType.INVENTORY_CONTAINER_GENERIC || inventoryType2 == InventoryType.INVENTORY_BACKPACK || inventoryType2 == InventoryType.INVENTORY_BANK || inventoryType2 == InventoryType.INVENTORY_BANK_EXTENSION || inventoryType2 == InventoryType.INVENTORY_PLAYER_PERSONAL_STRONG_BOX || inventoryType2 == InventoryType.INVENTORY_CLAN_VAULT || inventoryType2 == InventoryType.INVENTORY_CLAN_VAULT2 || inventoryType2 == InventoryType.INVENTORY_CLAN_VAULT3 || inventoryType2 == InventoryType.INVENTORY_CLAN_VAULT4 || inventoryType2 == InventoryType.INVENTORY_CLAN_VAULT5 || inventoryType2 == InventoryType.INVENTORY_PLAYER_PARTY_STRONG_BOX || inventoryType2 == InventoryType.INVENTORY_PLAYER_CLAN_STRONG_BOX || inventoryType2 == InventoryType.INVENTORY_PLAYER_SHIP_STRONG_BOX || inventoryType2 == InventoryType.INVENTORY_PLAYER_SHIP_CLAN_STRONG_BOX || inventoryType2 == InventoryType.INVENTORY_PLAYER_LOOTABLE_PERSONAL_STRONG_BOX || inventoryType2 == InventoryType.INVENTORY_PLAYER_LOOTABLE_PARTY_STRONG_BOX || inventoryType2 == InventoryType.INVENTORY_PLAYER_LOOTABLE_CLAN_STRONG_BOX || inventoryType2 == InventoryType.INVENTORY_PLAYER_LOOTABLE_SHIP_STRONG_BOX || inventoryType2 == InventoryType.INVENTORY_PLAYER_LOOTABLE_SHIP_CLAN_STRONG_BOX || inventoryType2 == InventoryType.INVENTORY_TRADING_OTHER || inventoryType2 == InventoryType.INVENTORY_TRADING_OWN || inventoryType2 == InventoryType.INVENTORY_CONTAINER_EXCHANGE || inventoryType2 == InventoryType.INVENTORY_LOOT_DROPPED_ITEM;
        return bl && bl2;
    }

    public static boolean alt(String string) {
        if (string == null) {
            nhv.aav((int)5, (String)"SFInventoryConstants", (String)"validateInventoryClassName() ClassName is null.");
            return false;
        }
        for (int i = 0; i < oix.length; ++i) {
            if (!oix[i].equalsIgnoreCase(string)) continue;
            return true;
        }
        nhv.aav((int)5, (String)"SFInventoryConstants", (String)("validateInventoryClassName() ClassName '" + string + "' is invalid."));
        return false;
    }

    public static boolean bbq(int n) {
        return (n & 1) > 0;
    }

    public static boolean bbr(int n) {
        return (n & 2) > 0;
    }

    public static boolean bbs(int n) {
        return (n & 4) > 0;
    }

    public static boolean bbt(int n) {
        return (n & 8) > 0;
    }

    public static boolean bbu(int n) {
        return (n & 0x10) > 0;
    }

    public static boolean bbv(int n) {
        return (n & 0x20) > 0;
    }

    public static boolean bbw(int n) {
        return (n & 0x40) > 0;
    }

    public static int alu(String string) {
        if (string == null) {
            nhv.aav((int)5, (String)"SFInventoryConstants", (String)"getNPCType() NPCName is null.");
            return -1;
        }
        for (int i = 0; i < oli.length; ++i) {
            if (!oli[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        nhv.aav((int)5, (String)"SFInventoryConstants", (String)("getNPCType() NPCName '" + string + "' is invalid."));
        return -1;
    }

    public static String bbx(int n) {
        if (n < 0 || n >= oli.length) {
            nhv.aav((int)5, (String)"SFInventoryConstants", (String)"getNPCName() NPCType is invalid.");
            return null;
        }
        return oli[n];
    }

    public static String[] fmy() {
        int n = 2;
        String[] stringArray = new String[oli.length - n];
        for (int i = 0; i < stringArray.length; ++i) {
            stringArray[i] = oli[i + n];
        }
        return stringArray;
    }

    public static int[] alv(String string) {
        if (string == null) {
            nhv.aav((int)5, (String)"SFInventoryConstants", (String)"getShaderParameters() ShaderName is null.");
            return null;
        }
        cda cda2 = (cda)olj.get(string);
        if (cda2 == null) {
            return null;
        }
        return cda2.oib;
    }

    private void fmz() {
        this.aaa("ShaderAnim.xml", new int[]{352, 354});
        this.aaa("ShaderAnimArmour.xml", new int[]{1232, 1234});
        this.aaa("ShaderAnimFace.xml", new int[]{352, 354});
    }

    private void aaa(String string, int[] nArray) {
        assert (string != null);
        assert (nArray != null);
        cda cda2 = new cda(string, nArray);
        try {
            olj.put(string, cda2);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public static boolean bby(int n) {
        return ResourceTree.adz(n, SFResourceConstants.ulo);
    }

    public static void wvt() {
        boolean bl = omy.containsKey(0);
        int n = omy.size();
        omy.clear();
        omz.fna();
        int n2 = omy.size();
        boolean bl2 = omy.containsKey(0);
        if (bl2) {
            nhv.aav((int)5, (String)"SFInventoryConstants", (String)("rebuildWiretapParamsMap() STILL keyed on 0 after the rebuild (" + n + " -> " + n2 + " entries). Some RT_ constant is assigned AFTER this runs, so those item types carry no per-instance attributes and nothing will show their rolled values."));
        } else if (bl) {
            nhv.aav((int)3, (String)"SFInventoryConstants", (String)("rebuildWiretapParamsMap() repaired a map that had been built before the resource tree: " + n + " -> " + n2 + " entries, and key 0 is gone."));
        }
    }

    public static cfg bbz(int n) {
        while (n > 0) {
            cfg cfg2 = (cfg)omy.get(n);
            if (cfg2 != null) {
                return cfg2;
            }
            n = ResourceTree.dxi(n);
        }
        return null;
    }

    private static int[] wvu() {
        int[] nArray = rnv.covt;
        int[] nArray2 = new int[3 + nArray.length];
        nArray2[0] = 1328;
        nArray2[1] = 1104;
        nArray2[2] = 4100;
        System.arraycopy(nArray, 0, nArray2, 3, nArray.length);
        return nArray2;
    }

    private void fna() {
        int[] nArray = null;
        int[] nArray2 = null;
        nArray = new int[]{1328, 1104, 12592, 12608, 4100};
        nArray2 = new int[]{1328, 5824, 12592, 4100, 12608, 1360};
        cfg cfg2 = new cfg(nArray2, nArray, true, true);
        omy.put(SFResourceConstants.ujp, cfg2);
        nArray = new int[]{1632, 2480, 2448, 2464, 1296, 1328, 1104, 4100};
        nArray2 = new int[]{1632, 2480, 2448, 2464, 1296, 1328, 4100};
        cfg2 = new cfg(nArray2, nArray, true, true);
        omy.put(SFResourceConstants.uht, cfg2);
        nArray = new int[]{1328, 1104, 3079, 4100};
        nArray2 = new int[]{1328, 1104, 3079, 4100};
        cfg2 = new cfg(nArray2, nArray, true, true);
        omy.put(SFResourceConstants.uby, cfg2);
        omy.put(SFResourceConstants.ubz, cfg2);
        omy.put(SFResourceConstants.ckrg, cfg2);
        omy.put(SFResourceConstants.ckrh, cfg2);
        cfg cfg3 = new cfg(new int[]{1328, 1104, 3079, 3082, 4100}, nArray, true, true);
        if (SFResourceConstants.clkc > 0) {
            omy.put(SFResourceConstants.clkc, cfg3);
        }
        if (SFResourceConstants.clke > 0) {
            omy.put(SFResourceConstants.clke, cfg3);
        }
        if (SFResourceConstants.clkd > 0) {
            omy.put(SFResourceConstants.clkd, cfg3);
        }
        if (SFResourceConstants.clkf > 0) {
            omy.put(SFResourceConstants.clkf, cfg3);
        }
        if (SFResourceConstants.conj > 0) {
            omy.put(SFResourceConstants.conj, cfg3);
        }
        if (SFResourceConstants.conz > 0) {
            omy.put(SFResourceConstants.conz, cfg3);
        }
        if (SFResourceConstants.cifv > 0) {
            omy.put(SFResourceConstants.cifv, cfg2);
        }
        if (SFResourceConstants.conk > 0) {
            omy.put(SFResourceConstants.conk, cfg2);
        }
        if (SFResourceConstants.conl > 0) {
            omy.put(SFResourceConstants.conl, cfg2);
        }
        nArray = new int[]{1328, 1232, 1234, 12672, 12704, 12592, 12608, 1104, 4100};
        nArray2 = new int[]{1328, 1232, 1234, 12672, 12704, 4100, 12592, 12608, 1360, 12688};
        cfg2 = new cfg(nArray2, nArray, true, true);
        omy.put(SFResourceConstants.uro, cfg2);
        cfg2 = new cfg(nArray2, nArray, true, true);
        omy.put(SFResourceConstants.uka, cfg2);
        nArray = new int[]{1328, 1232, 1234, 12672, 12704, 768, 1104, 4100, 1467, 1450, 1451, 12592, 12608, 1468, 12544};
        nArray2 = new int[]{1328, 1232, 1234, 12672, 12704, 768, 4100, 1467, 1450, 1451, 1468, 12544, 12592, 12608, 1360, 12688};
        cfg2 = new cfg(nArray2, nArray, true, true);
        omy.put(SFResourceConstants.ujb, cfg2);
        cfg2 = new cfg(nArray2, nArray, true, true);
        omy.put(SFResourceConstants.ujc, cfg2);
        cfg2 = new cfg(nArray2, nArray, true, true);
        omy.put(SFResourceConstants.ulo, cfg2);
        nArray = new int[]{1328, 1104, 4100, 12592, 12608, 12560};
        nArray2 = new int[]{1328, 4100, 12560, 12592, 12608, 1360};
        cfg2 = new cfg(nArray2, nArray, false, false);
        omy.put(SFResourceConstants.ulc, cfg2);
        nArray = new int[]{1328, 640, 12592, 12608, 1104, 4100};
        nArray2 = new int[]{1328, 640, 4100, 12592, 12608, 1360};
        cfg2 = new cfg(nArray2, nArray, false, false);
        omy.put(SFResourceConstants.ugj, cfg2);
        nArray = new int[]{1328, 1104, 12592, 12608, 4100};
        nArray2 = new int[]{1328, 4100, 12592, 12608, 1360};
        cfg2 = new cfg(nArray2, nArray, false, false);
        omy.put(SFResourceConstants.uky, cfg2);
        nArray = new int[]{1328, 10384, 12592, 12608, 1104, 4100};
        nArray2 = new int[]{1328, 10384, 4100, 12592, 12608, 1360};
        cfg2 = new cfg(nArray2, nArray, false, false);
        omy.put(SFResourceConstants.vcv, cfg2);
        nArray = new int[]{1328, 1232, 1234, 12672, 12704, 624, 640, 1104, 4100, 12592, 12608, 12624, 12640, 12656, 1360};
        nArray2 = new int[]{1328, 1232, 1234, 12672, 12704, 624, 640, 4100, 12592, 12608, 12624, 12640, 12656, 1360, 12688};
        cfg2 = new cfg(nArray2, nArray, true, false);
        omy.put(SFResourceConstants.ugn, cfg2);
        nArray = new int[]{1328, 1104, 4100};
        nArray2 = new int[]{1328, 4100};
        cfg2 = new cfg(nArray2, nArray, false, false);
        omy.put(SFResourceConstants.ugp, cfg2);
        nArray = new int[]{1328, 1104, 12592, 12608, 4100};
        nArray2 = new int[]{1328, 4100, 12592, 12608, 1360};
        cfg2 = new cfg(nArray2, nArray, false, false);
        omy.put(SFResourceConstants.vai, cfg2);
        nArray = new int[]{1328, 9632, 9648, 1248, 1264, 1104, 10368, 12592, 12608, 4100};
        nArray2 = new int[]{1328, 9632, 9648, 1248, 1264, 10368, 4100, 12592, 12608, 1360};
        cfg2 = new cfg(nArray2, nArray, false, false);
        omy.put(SFResourceConstants.vaj, cfg2);
        nArray = new int[]{1328, 1264, 1104, 10368, 4100};
        nArray2 = new int[]{1328, 1264, 10368, 4100};
        cfg2 = new cfg(nArray2, nArray, false, false);
        omy.put(SFResourceConstants.ule, cfg2);
        nArray = new int[]{1328, 10976, 1104, 4100, 10368};
        nArray2 = new int[]{1328, 10976, 4100, 10368};
        cfg2 = new cfg(nArray2, nArray, false, false);
        omy.put(SFResourceConstants.ulz, cfg2);
        nArray = new int[]{1328, 624, 640, 1104, 12592, 12608, 4100};
        nArray2 = new int[]{1328, 624, 640, 4100, 12608, 1360};
        cfg2 = new cfg(nArray2, nArray, false, false);
        omy.put(SFResourceConstants.ugw, cfg2);
        nArray = new int[]{1328, 1232, 1234, 12672, 12704, 1104, 12592, 12608, 4100};
        nArray2 = new int[]{1328, 1232, 1234, 12672, 12704, 4100, 12592, 12608, 1360, 12688};
        cfg2 = new cfg(nArray2, nArray, false, false);
        omy.put(SFResourceConstants.urk, cfg2);
        nArray = new int[]{1328, 1232, 1234, 12672, 12704, 624, 656, 640, 1104, 12592, 12608, 12624, 12640, 12656, 4100};
        nArray2 = new int[]{1328, 1232, 1234, 12672, 12704, 624, 656, 640, 656, 688, 4100, 12592, 12608, 12624, 12640, 12656, 1360, 12688};
        cfg2 = new cfg(nArray2, nArray, true, false);
        omy.put(SFResourceConstants.uge, cfg2);
        omy.put(SFResourceConstants.ugo, cfg2);
        nArray = new int[]{1328, 624, 640, 1104, 4100};
        nArray2 = new int[]{1328, 624, 640, 656, 688, 4100};
        cfg2 = new cfg(nArray2, nArray, false, false);
        omy.put(SFResourceConstants.ugq, cfg2);
        omy.put(SFResourceConstants.ugr, cfg2);
        nArray = new int[]{10368, 3080, 3081, 12592, 12608, 4100};
        nArray2 = new int[]{10368, 3080, 3081, 4100, 12592, 12608, 1360};
        cfg2 = new cfg(nArray2, nArray, false, false);
        omy.put(SFResourceConstants.ukc, cfg2);
        nArray = new int[]{10368, 1104, 1248, 1266, 1265, 4100, 1472, 9648};
        nArray2 = new int[]{10368, 1104, 1248, 1266, 1265, 4100, 1472, 9648};
        cfg2 = new cfg(nArray2, nArray, false, false);
        omy.put(SFResourceConstants.urt, cfg2);
        nArray = new int[]{1328, 11040, 11056, 11072, 1104, 12592, 12608, 4100};
        nArray2 = new int[]{1328, 11040, 11056, 11072, 4100, 12592, 12608, 1360};
        cfg2 = new cfg(nArray2, nArray, true, false);
        omy.put(SFResourceConstants.umi, cfg2);
        nArray = new int[]{1328, 10384, 11296, 11280, 1104, 4100, 12592, 12608, 1360};
        nArray2 = new int[]{1328, 10384, 11296, 11280, 1104, 4100, 12592, 12608, 1360};
        cfg2 = new cfg(nArray2, nArray, false, false);
        omy.put(SFResourceConstants.uml, cfg2);
        nArray = new int[]{1328, 12576, 1104, 4100, 12592, 12608, 1360};
        nArray2 = new int[]{1328, 12576, 1104, 4100, 12592, 12608, 1360};
        cfg2 = new cfg(nArray2, nArray, false, false);
        omy.put(SFResourceConstants.umk, cfg2);
        nArray = SFInventoryConstants.wvu();
        nArray2 = SFInventoryConstants.wvu();
        cfg2 = new cfg(nArray2, nArray, false, false);
        omy.put(SFResourceConstants.conq, cfg2);
        omy.put(SFResourceConstants.conr, cfg2);
        omy.put(SFResourceConstants.cons, cfg2);
        omy.put(SFResourceConstants.cont, cfg2);
        omy.put(SFResourceConstants.conu, cfg2);
        nArray = new int[]{1328, 1104, 9472, 12352, 12592, 12608, 1360, 4100};
        nArray2 = new int[]{1328, 1104, 9472, 12352, 12592, 12608, 1360, 4100};
        cfg2 = new cfg(nArray2, nArray, false, false);
    }

    private SFInventoryConstants() {
        this.fmw();
        this.fmz();
        this.fna();
    }
}

