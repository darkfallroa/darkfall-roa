// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumMap;
import java.util.Map;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;

public class gsr {
    private static final Map hCM = new EnumMap(SFInventoryConstants.InventoryType.class);
    public static final String hCN = "SFInventoryPlayerServer";
    public static final String hCO = "SFInventoryStorageServer";
    private static final String[] hCP = new String[]{"SFInventoryPlayerServer", "SFInventoryStorageServer"};
    public static final int hCQ = 1;
    public static final int hCR = 2;
    public static final int hCS = 4;
    public static final int hCT = 8;
    public static final int hCU = 16;
    public static final int hCV = 32;
    public static final int hCW = 64;
    public static final int hCX = 1;
    public static final int hCY = 2;
    public static final int hCZ = 3;
    public static final int hDa = 4;
    public static final int hDb = 5;
    public static final int hDc = 6;
    public static final int hDd = 7;
    public static final int hDe = 8;
    public static final int hDf = 9;
    public static final int hDg = 10;
    public static final int hDh = 11;
    public static final int hDi = 12;
    public static final int hDj = 13;
    public static final int hDk = 14;
    public static final int hDl = 15;
    public static final int hDm = 16;
    public static final int hDn = 17;
    public static final int hDo = 18;
    public static final int hDp = 19;
    public static final int hDq = 20;
    public static final int hDr = 21;
    public static final int hDs = 22;
    public static final int hDt = 23;
    public static final int hDu = 24;
    public static final int hDv = 25;
    public static final int hDw = 26;
    public static final int hDx = 27;
    public static final int hDy = 28;
    public static final int hDz = 29;
    public static final int hDA = 30;
    public static final int hDB = 31;
    public static final int hDC = 32;
    public static final int hDD = 33;
    public static final int hDE = 34;
    public static final int hDF = 35;
    public static final int hDG = 36;
    public static final int hDH = 37;
    public static final int hDI = 38;
    public static final int hDJ = 39;
    public static final int hDK = 40;
    public static final int hDL = 41;
    public static final int hDM = 42;
    public static final int hDN = 43;
    public static final int hDO = 44;
    public static final int hDP = 45;
    public static final int hDQ = 46;
    public static final int hDR = 47;
    public static final int hDS = 48;
    public static final int hDT = 49;
    public static final int hDU = 50;
    public static final int hDV = 51;
    public static final int hDW = 52;
    public static final int hDX = 53;
    public static final int hDY = 54;
    public static final int hDZ = 55;
    private static final String[] hEa = new String[]{"Undefined NPC", "NPC None", "NPC Arcanist", "NPC Baker 01", "NPC Baker 02", "NPC Butcher 01", "NPC Butcher 02", "NPC Blacksmith", "NPC Gemcutter", "NPC Herbalist", "NPC Innkeeper", "NPC Shipwright", "NPC Shopkeeper", "NPC Stable Master", "NPC Thaumaturgist", "NPC Workshop", "NPC Mage Trainer", "NPC Melee Trainer", "NPC Ranged Trainer", "NPC Rogue Trainer", "NPC Fighter's Guild Representative", "NPC Healer", "NPC Librarian", "NPC Mage Guild Representative", "NPC Pedestrian Female", "NPC Pedestrian Male", "NPC Guard Archer", "NPC Guard Elite", "NPC Guard Private", "NPC Guard Sergeant", "NPC Guard Lieutenant", "NPC Captain", "NPC Citizent", "NPC Councilman", "NPC General", "NPC Guildmaster", "NPC High Priest", "NPC Merchant", "NPC Noble", "NPC Army Officer 01", "NPC Army Officer 02", "NPC Robe Wearing 01", "NPC Robe Wearing 02", "NPC Citizen 01", "NPC Citizen 02", "NPC Shopkeeper 01", "NPC Shopkeeper 02", "NPC Shopkeeper 03", "NPC Mage Guild 01", "NPC Mage Guild 02", "NPC Fighter Guild 01", "NPC Fighter Guild 02", "NPC Blacksmith 01", "NPC Blacksmith 02", "NCP TradingRoute 01", "NPC Player House Vendor 01"};
    private static Map hEb = kvs.cgz();
    private static dux ResourceTree = hsj.bvJ();
    public static final double hEc = 5.0;
    public static final double hEd = 2.5;
    public static final double hEe = 20.0;
    public static final double hEf = 3.5;
    public static final double hEg = 10.0;
    public static final double hEh = 7.5;
    public static final double hEi = 3.0;
    public static final double hEj = 1.0;
    public static final double hEk = 0.5;
    public static final double hEl = 0.1;
    public static final double hEm = 0.5;
    public static final double hEn = 300.0;
    public static float hEo = 300.0f;
    public static final int hEp = 500;
    public static final int hEq = 1000000000;
    public static final float hEr = 1.0f;
    public static final int hEs = 6;
    public static final int hEt = 5;
    public static final int hEu = 999;
    public static final int hEv = 2000;
    public static final float hEw = 0.5f;
    public static final float hEx = 0.025f;
    public static final float hEy = 77.0f;
    public static final float hEz = 55.0f;
    public static final float hEA = 0.35f;
    public static final int hEB = 1;
    public static final int hEC = 3;
    public static final int hED = 100;
    private static Map hEE = kvs.cgz();
    private static gsr hEF = new gsr();

    public static boolean a(SFInventoryConstants.InventoryType inventoryType, SFInventoryConstants.InventoryType inventoryType2, SFInventoryConstants.InventoryType inventoryType3, SFInventoryConstants.InventoryType inventoryType4, boolean bl, int n) {
        if (inventoryType == null) {
            dkh.c((int)5, (String)"SFInventoryConstants", (String)"canMoveItem() FromRootInventoryType is null.");
            return false;
        }
        if (inventoryType2 == null) {
            dkh.c((int)5, (String)"SFInventoryConstants", (String)"canMoveItem() FromInventoryType is null.");
            return false;
        }
        if (inventoryType3 == null) {
            dkh.c((int)5, (String)"SFInventoryConstants", (String)"canMoveItem() ToRootInventoryType is null.");
            return false;
        }
        if (inventoryType4 == null) {
            dkh.c((int)5, (String)"SFInventoryConstants", (String)"canMoveItem() ToInventoryType is null.");
            return false;
        }
        if (n <= 0) {
            dkh.c((int)5, (String)"SFInventoryConstants", (String)"canMoveItem() ItemResourceType is invalid.");
            return false;
        }
        if (!SFInventoryConstants.InventoryType.isValidRootInventoryType((SFInventoryConstants.InventoryType)inventoryType)) {
            dkh.c((int)5, (String)"SFInventoryConstants", (String)("canMoveItem() FromRootInventoryType=" + inventoryType + " is not a valid root inventorytype."));
            return false;
        }
        if (!SFInventoryConstants.InventoryType.isValidRootInventoryType((SFInventoryConstants.InventoryType)inventoryType3)) {
            dkh.c((int)5, (String)"SFInventoryConstants", (String)("canMoveItem() ToRootInventoryType=" + inventoryType3 + " is not a valid root inventorytype."));
            return false;
        }
        SFInventoryConstants.InventoryType inventoryType5 = SFInventoryConstants.InventoryType.c((SFInventoryConstants.InventoryType)inventoryType) ? inventoryType2 : inventoryType;
        SFInventoryConstants.InventoryType inventoryType6 = SFInventoryConstants.InventoryType.c((SFInventoryConstants.InventoryType)inventoryType3) ? inventoryType4 : inventoryType3;
        lsf[] lsfArray = (lsf[])hCM.get(inventoryType5);
        if (lsfArray == null) {
            dkh.c((int)5, (String)"SFInventoryConstants", (String)("canMoveItem() No rules defined for FromType " + inventoryType5));
            return false;
        }
        boolean bl2 = false;
        int n2 = lsfArray.length;
        for (int i = 0; i < n2; ++i) {
            if (lsfArray[i].gWe != inventoryType6) continue;
            bl2 = true;
            if (!SFInventoryConstants.InventoryType.c((SFInventoryConstants.InventoryType)inventoryType)) {
                bl2 = true;
            } else if (SFInventoryConstants.InventoryType.c((SFInventoryConstants.InventoryType)inventoryType3)) {
                bl2 = true;
            } else if (lft.Km(n)) {
                bl2 = false;
            }
            if (inventoryType6 != SFInventoryConstants.InventoryType.INVENTORY_CONTAINER_EXCHANGE || lft.Jc(n)) continue;
            bl2 = false;
        }
        return bl2;
    }

    private void bjd() {
        lsf[] lsfArray = new lsf[]{};
        hCM.put(SFInventoryConstants.InventoryType.INVENTORY_NONE, lsfArray);
        lsfArray = new lsf[]{new lsf(SFInventoryConstants.InventoryType.INVENTORY_NONE), new lsf(SFInventoryConstants.InventoryType.INVENTORY_BACKPACK), new lsf(SFInventoryConstants.InventoryType.INVENTORY_BANK), new lsf(SFInventoryConstants.InventoryType.INVENTORY_CLAN_VAULT), new lsf(SFInventoryConstants.InventoryType.INVENTORY_PLAYER_HOUSE_BANK), new lsf(SFInventoryConstants.InventoryType.INVENTORY_TRADING_OWN), new lsf(SFInventoryConstants.InventoryType.INVENTORY_WOODENCRATE), new lsf(SFInventoryConstants.InventoryType.INVENTORY_PLAYER_PERSONAL_STRONG_BOX), new lsf(SFInventoryConstants.InventoryType.INVENTORY_PLAYER_PARTY_STRONG_BOX), new lsf(SFInventoryConstants.InventoryType.INVENTORY_PLAYER_CLAN_STRONG_BOX), new lsf(SFInventoryConstants.InventoryType.INVENTORY_PLAYER_SHIP_STRONG_BOX), new lsf(SFInventoryConstants.InventoryType.INVENTORY_PLAYER_SHIP_CLAN_STRONG_BOX), new lsf(SFInventoryConstants.InventoryType.INVENTORY_CONTAINER_ENCHANTMENT), new lsf(SFInventoryConstants.InventoryType.INVENTORY_CONTAINER_EXCHANGE), new lsf(SFInventoryConstants.InventoryType.INVENTORY_CONTAINER_GENERIC), new lsf(SFInventoryConstants.InventoryType.INVENTORY_CONTAINER_PAPERDOLL)};
        hCM.put(SFInventoryConstants.InventoryType.INVENTORY_BACKPACK, lsfArray);
        lsfArray = new lsf[]{new lsf(SFInventoryConstants.InventoryType.INVENTORY_NONE), new lsf(SFInventoryConstants.InventoryType.INVENTORY_BACKPACK)};
        hCM.put(SFInventoryConstants.InventoryType.INVENTORY_PLAYER_PERSONAL_STRONG_BOX, lsfArray);
        hCM.put(SFInventoryConstants.InventoryType.INVENTORY_PLAYER_PARTY_STRONG_BOX, lsfArray);
        hCM.put(SFInventoryConstants.InventoryType.INVENTORY_PLAYER_CLAN_STRONG_BOX, lsfArray);
        hCM.put(SFInventoryConstants.InventoryType.INVENTORY_PLAYER_SHIP_STRONG_BOX, lsfArray);
        hCM.put(SFInventoryConstants.InventoryType.INVENTORY_PLAYER_SHIP_CLAN_STRONG_BOX, lsfArray);
        hCM.put(SFInventoryConstants.InventoryType.INVENTORY_PLAYER_SHIP_FISH_BOX, lsfArray);
        hCM.put(SFInventoryConstants.InventoryType.INVENTORY_PLAYER_LOOTABLE_PERSONAL_STRONG_BOX, lsfArray);
        hCM.put(SFInventoryConstants.InventoryType.INVENTORY_PLAYER_LOOTABLE_PARTY_STRONG_BOX, lsfArray);
        hCM.put(SFInventoryConstants.InventoryType.INVENTORY_PLAYER_LOOTABLE_CLAN_STRONG_BOX, lsfArray);
        hCM.put(SFInventoryConstants.InventoryType.INVENTORY_PLAYER_LOOTABLE_SHIP_STRONG_BOX, lsfArray);
        hCM.put(SFInventoryConstants.InventoryType.INVENTORY_PLAYER_LOOTABLE_SHIP_CLAN_STRONG_BOX, lsfArray);
        hCM.put(SFInventoryConstants.InventoryType.INVENTORY_SHIP_FLOATING_STRONG_BOX, lsfArray);
        lsfArray = new lsf[]{new lsf(SFInventoryConstants.InventoryType.INVENTORY_NONE), new lsf(SFInventoryConstants.InventoryType.INVENTORY_BACKPACK), new lsf(SFInventoryConstants.InventoryType.INVENTORY_BANK), new lsf(SFInventoryConstants.InventoryType.INVENTORY_CONTAINER_GENERIC)};
        hCM.put(SFInventoryConstants.InventoryType.INVENTORY_BANK, lsfArray);
        lsfArray = new lsf[]{new lsf(SFInventoryConstants.InventoryType.INVENTORY_NONE), new lsf(SFInventoryConstants.InventoryType.INVENTORY_BACKPACK), new lsf(SFInventoryConstants.InventoryType.INVENTORY_CLAN_VAULT), new lsf(SFInventoryConstants.InventoryType.INVENTORY_CONTAINER_GENERIC)};
        hCM.put(SFInventoryConstants.InventoryType.INVENTORY_CLAN_VAULT, lsfArray);
        lsfArray = new lsf[]{new lsf(SFInventoryConstants.InventoryType.INVENTORY_BACKPACK), new lsf(SFInventoryConstants.InventoryType.INVENTORY_LOOT_MONSTER), new lsf(SFInventoryConstants.InventoryType.INVENTORY_CONTAINER_GENERIC)};
        hCM.put(SFInventoryConstants.InventoryType.INVENTORY_LOOT_MONSTER, lsfArray);
        lsfArray = new lsf[]{new lsf(SFInventoryConstants.InventoryType.INVENTORY_BACKPACK), new lsf(SFInventoryConstants.InventoryType.INVENTORY_LOOT_PLAYER), new lsf(SFInventoryConstants.InventoryType.INVENTORY_CONTAINER_GENERIC)};
        hCM.put(SFInventoryConstants.InventoryType.INVENTORY_LOOT_PLAYER, lsfArray);
        lsfArray = new lsf[]{new lsf(SFInventoryConstants.InventoryType.INVENTORY_NONE), new lsf(SFInventoryConstants.InventoryType.INVENTORY_BACKPACK), new lsf(SFInventoryConstants.InventoryType.INVENTORY_PLAYER_HOUSE_BANK), new lsf(SFInventoryConstants.InventoryType.INVENTORY_CONTAINER_GENERIC)};
        hCM.put(SFInventoryConstants.InventoryType.INVENTORY_PLAYER_HOUSE_BANK, lsfArray);
        lsfArray = new lsf[]{};
        hCM.put(SFInventoryConstants.InventoryType.INVENTORY_TRADING_OTHER, lsfArray);
        lsfArray = new lsf[]{new lsf(SFInventoryConstants.InventoryType.INVENTORY_NONE), new lsf(SFInventoryConstants.InventoryType.INVENTORY_BACKPACK), new lsf(SFInventoryConstants.InventoryType.INVENTORY_BANK), new lsf(SFInventoryConstants.InventoryType.INVENTORY_CLAN_VAULT), new lsf(SFInventoryConstants.InventoryType.INVENTORY_PLAYER_HOUSE_BANK), new lsf(SFInventoryConstants.InventoryType.INVENTORY_PLAYER_PERSONAL_STRONG_BOX), new lsf(SFInventoryConstants.InventoryType.INVENTORY_PLAYER_PARTY_STRONG_BOX), new lsf(SFInventoryConstants.InventoryType.INVENTORY_PLAYER_CLAN_STRONG_BOX), new lsf(SFInventoryConstants.InventoryType.INVENTORY_PLAYER_SHIP_STRONG_BOX), new lsf(SFInventoryConstants.InventoryType.INVENTORY_PLAYER_SHIP_CLAN_STRONG_BOX), new lsf(SFInventoryConstants.InventoryType.INVENTORY_CONTAINER_GENERIC)};
        hCM.put(SFInventoryConstants.InventoryType.INVENTORY_TRADING_OWN, lsfArray);
        lsfArray = new lsf[]{};
        hCM.put(SFInventoryConstants.InventoryType.INVENTORY_VENDOR, lsfArray);
        lsfArray = new lsf[]{new lsf(SFInventoryConstants.InventoryType.INVENTORY_BACKPACK), new lsf(SFInventoryConstants.InventoryType.INVENTORY_WOODENCRATE), new lsf(SFInventoryConstants.InventoryType.INVENTORY_CONTAINER_GENERIC)};
        hCM.put(SFInventoryConstants.InventoryType.INVENTORY_LOOT_PLAYER, lsfArray);
        lsfArray = new lsf[]{new lsf(SFInventoryConstants.InventoryType.INVENTORY_NONE), new lsf(SFInventoryConstants.InventoryType.INVENTORY_BACKPACK), new lsf(SFInventoryConstants.InventoryType.INVENTORY_CONTAINER_ENCHANTMENT), new lsf(SFInventoryConstants.InventoryType.INVENTORY_CONTAINER_EXCHANGE), new lsf(SFInventoryConstants.InventoryType.INVENTORY_CONTAINER_GENERIC)};
        hCM.put(SFInventoryConstants.InventoryType.INVENTORY_CONTAINER_ENCHANTMENT, lsfArray);
        lsfArray = new lsf[]{new lsf(SFInventoryConstants.InventoryType.INVENTORY_NONE), new lsf(SFInventoryConstants.InventoryType.INVENTORY_BACKPACK), new lsf(SFInventoryConstants.InventoryType.INVENTORY_CONTAINER_ENCHANTMENT), new lsf(SFInventoryConstants.InventoryType.INVENTORY_CONTAINER_EXCHANGE), new lsf(SFInventoryConstants.InventoryType.INVENTORY_CONTAINER_GENERIC)};
        hCM.put(SFInventoryConstants.InventoryType.INVENTORY_CONTAINER_EXCHANGE, lsfArray);
        lsfArray = new lsf[]{new lsf(SFInventoryConstants.InventoryType.INVENTORY_NONE), new lsf(SFInventoryConstants.InventoryType.INVENTORY_BACKPACK), new lsf(SFInventoryConstants.InventoryType.INVENTORY_BANK), new lsf(SFInventoryConstants.InventoryType.INVENTORY_CLAN_VAULT), new lsf(SFInventoryConstants.InventoryType.INVENTORY_PLAYER_HOUSE_BANK), new lsf(SFInventoryConstants.InventoryType.INVENTORY_TRADING_OWN), new lsf(SFInventoryConstants.InventoryType.INVENTORY_WOODENCRATE), new lsf(SFInventoryConstants.InventoryType.INVENTORY_PLAYER_PERSONAL_STRONG_BOX), new lsf(SFInventoryConstants.InventoryType.INVENTORY_PLAYER_PARTY_STRONG_BOX), new lsf(SFInventoryConstants.InventoryType.INVENTORY_PLAYER_CLAN_STRONG_BOX), new lsf(SFInventoryConstants.InventoryType.INVENTORY_PLAYER_SHIP_STRONG_BOX), new lsf(SFInventoryConstants.InventoryType.INVENTORY_PLAYER_SHIP_CLAN_STRONG_BOX), new lsf(SFInventoryConstants.InventoryType.INVENTORY_CONTAINER_ENCHANTMENT), new lsf(SFInventoryConstants.InventoryType.INVENTORY_CONTAINER_EXCHANGE), new lsf(SFInventoryConstants.InventoryType.INVENTORY_CONTAINER_GENERIC), new lsf(SFInventoryConstants.InventoryType.INVENTORY_CONTAINER_PAPERDOLL)};
        hCM.put(SFInventoryConstants.InventoryType.INVENTORY_CONTAINER_GENERIC, lsfArray);
        lsfArray = new lsf[]{new lsf(SFInventoryConstants.InventoryType.INVENTORY_NONE), new lsf(SFInventoryConstants.InventoryType.INVENTORY_BACKPACK), new lsf(SFInventoryConstants.InventoryType.INVENTORY_CONTAINER_GENERIC), new lsf(SFInventoryConstants.InventoryType.INVENTORY_CONTAINER_PAPERDOLL)};
        hCM.put(SFInventoryConstants.InventoryType.INVENTORY_CONTAINER_PAPERDOLL, lsfArray);
    }

    public static boolean kM(String string) {
        if (string == null) {
            dkh.c((int)5, (String)"SFInventoryConstants", (String)"validateInventoryClassName() ClassName is null.");
            return false;
        }
        for (int i = 0; i < hCP.length; ++i) {
            if (!hCP[i].equalsIgnoreCase(string)) continue;
            return true;
        }
        dkh.c((int)5, (String)"SFInventoryConstants", (String)("validateInventoryClassName() ClassName '" + string + "' is invalid."));
        return false;
    }

    public static boolean xj(int n) {
        return (n & 1) > 0;
    }

    public static boolean xk(int n) {
        return (n & 2) > 0;
    }

    public static boolean xl(int n) {
        return (n & 4) > 0;
    }

    public static boolean xm(int n) {
        return (n & 8) > 0;
    }

    public static boolean xn(int n) {
        return (n & 0x10) > 0;
    }

    public static boolean xo(int n) {
        return (n & 0x20) > 0;
    }

    public static boolean xp(int n) {
        return (n & 0x40) > 0;
    }

    public static int kN(String string) {
        if (string == null) {
            dkh.c((int)5, (String)"SFInventoryConstants", (String)"getNPCType() NPCName is null.");
            return -1;
        }
        for (int i = 0; i < hEa.length; ++i) {
            if (!hEa[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        dkh.c((int)5, (String)"SFInventoryConstants", (String)("getNPCType() NPCName '" + string + "' is invalid."));
        return -1;
    }

    public static String xq(int n) {
        if (n < 0 || n >= hEa.length) {
            dkh.c((int)5, (String)"SFInventoryConstants", (String)"getNPCName() NPCType is invalid.");
            return null;
        }
        return hEa[n];
    }

    public static String[] bje() {
        int n = 2;
        String[] stringArray = new String[hEa.length - n];
        for (int i = 0; i < stringArray.length; ++i) {
            stringArray[i] = hEa[i + n];
        }
        return stringArray;
    }

    public static int[] kO(String string) {
        if (string == null) {
            dkh.c((int)5, (String)"SFInventoryConstants", (String)"getShaderParameters() ShaderName is null.");
            return null;
        }
        eaa eaa2 = (eaa)hEb.get(string);
        if (eaa2 == null) {
            return null;
        }
        return eaa2.baa;
    }

    private void bjf() {
        this.a("ShaderAnim.xml", new int[]{352, 354});
        this.a("ShaderAnimArmour.xml", new int[]{1232, 1234});
        this.a("ShaderAnimFace.xml", new int[]{352, 354});
    }

    private void a(String string, int[] nArray) {
        assert (string != null);
        assert (nArray != null);
        eaa eaa2 = new eaa(string, nArray);
        hEb.put(string, eaa2);
    }

    public static fln xr(int n) {
        fln fln2 = DfTalismans.wireParams(n);
        if (fln2 != null) {
            return fln2;
        }
        while (n > 0) {
            fln fln3 = (fln)hEE.get(n);
            if (fln3 != null) {
                return fln3;
            }
            n = ResourceTree.ph(n);
        }
        return null;
    }

    private void bjg() {
        int[] nArray = null;
        int[] nArray2 = null;
        nArray = new int[]{1328, 1104};
        nArray2 = new int[]{1328, 5824};
        fln fln2 = new fln(nArray2, nArray, true, true);
        hEE.put(lft.laa, fln2);
        nArray = new int[]{1328, 1232, 1234, 1104};
        nArray2 = new int[]{1328, 1232, 1234};
        fln2 = new fln(nArray2, nArray, true, true);
        hEE.put(lft.lcu, fln2);
        fln2 = new fln(nArray2, nArray, true, true);
        hEE.put(lft.lah, fln2);
        nArray = new int[]{1328, 1232, 1234, 768, 1104};
        nArray2 = new int[]{1328, 1232, 1234, 768};
        fln2 = new fln(nArray2, nArray, true, true);
        hEE.put(lft.kZU, fln2);
        fln2 = new fln(nArray2, nArray, true, true);
        hEE.put(lft.laG, fln2);
        nArray = new int[]{1328, 640, 1104};
        nArray2 = new int[]{1328, 640};
        fln2 = new fln(nArray2, nArray, false, false);
        hEE.put(lft.kZk, fln2);
        nArray = new int[]{1328, 1104};
        nArray2 = new int[]{1328};
        fln2 = new fln(nArray2, nArray, false, false);
        hEE.put(lft.lau, fln2);
        nArray = new int[]{1328, 10384, 1104};
        nArray2 = new int[]{1328, 10384};
        fln2 = new fln(nArray2, nArray, false, false);
        hEE.put(lft.lfA, fln2);
        nArray = new int[]{1328, 1232, 1234, 624, 640, 1104};
        nArray2 = new int[]{1328, 1232, 1234, 624, 640};
        fln2 = new fln(nArray2, nArray, true, false);
        hEE.put(lft.kZm, fln2);
        nArray = new int[]{1328, 1104};
        nArray2 = new int[]{1328};
        fln2 = new fln(nArray2, nArray, false, false);
        hEE.put(lft.kZo, fln2);
        nArray = new int[]{1328, 1104};
        nArray2 = new int[]{1328};
        fln2 = new fln(nArray2, nArray, false, false);
        hEE.put(lft.leU, fln2);
        nArray = new int[]{1328, 9632, 9648, 1248, 1104};
        nArray2 = new int[]{1328, 9632, 9648, 1248};
        fln2 = new fln(nArray2, nArray, false, false);
        hEE.put(lft.leV, fln2);
        nArray = new int[]{1328, 10976, 1104};
        nArray2 = new int[]{1328, 10976};
        fln2 = new fln(nArray2, nArray, false, false);
        hEE.put(lft.laR, fln2);
        nArray = new int[]{1328, 624, 640, 1104};
        nArray2 = new int[]{1328, 624, 640};
        fln2 = new fln(nArray2, nArray, false, false);
        hEE.put(lft.kZv, fln2);
        nArray = new int[]{1328, 1232, 1234, 1104};
        nArray2 = new int[]{1328, 1232, 1234};
        fln2 = new fln(nArray2, nArray, false, false);
        hEE.put(lft.lcr, fln2);
        nArray = new int[]{1328, 1232, 1234, 624, 640, 1104};
        nArray2 = new int[]{1328, 1232, 1234, 624, 640, 656, 688};
        fln2 = new fln(nArray2, nArray, true, false);
        hEE.put(lft.kZf, fln2);
        hEE.put(lft.kZn, fln2);
        nArray = new int[]{1328, 624, 640, 1104};
        nArray2 = new int[]{1328, 624, 640, 656, 688};
        fln2 = new fln(nArray2, nArray, false, false);
        hEE.put(lft.kZp, fln2);
        hEE.put(lft.kZq, fln2);
        nArray = new int[]{10368};
        nArray2 = new int[]{10368};
        fln2 = new fln(nArray2, nArray, false, false);
        hEE.put(lft.laj, fln2);
    }

    private gsr() {
        this.bjd();
        this.bjf();
        this.bjg();
    }

    public static /* synthetic */ dux bjh() {
        return ResourceTree;
    }
}

