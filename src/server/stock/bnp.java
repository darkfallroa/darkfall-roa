// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.util.SFGUID;

public class bnp {
    public static final String cGT = "all";
    public static final String cGU = "backpack";
    public static final String cGV = "bank";
    public static final String cGW = "clanvault";
    public static final String cGX = "housevault";
    public static final String cGY = "housevendor";
    private SFGUID cGZ = null;
    private String cV = null;
    private SFGUID Uk = null;
    private int FO = -1;
    private String cHa = null;
    private String cHb = null;
    private int cHc = -1;
    private int cHd = 0;
    private int cHe = 0;
    private dij[] cHf = null;
    private int cHg = -1;
    private dij[] cHh = null;
    private int cHi = -1;
    private dij[] cHj = null;
    private int cHk = -1;
    private dij[] cHl = null;
    private int cHm = -1;
    private dij[] cHn = null;
    private int cHo = -1;

    public bnp(gnw gnw2, fgk fgk2) {
        this.cGZ = gnw2.cC();
        this.cV = fgk2.gbP[0].rH;
        this.Uk = fgk2.gbP[0].hFC;
        this.FO = gnw2.FO;
        if (this.FO == 41) {
            this.cHb = gnw2.hwi;
            this.cHc = hsj.bvJ().getType(this.cHb);
        } else if (this.FO == 42) {
            String string = this.cHa = gnw2.hwi == null ? cGT : gnw2.hwi;
            if (this.cHa.compareToIgnoreCase(cGT) == 0) {
                this.cHa = cGT;
            } else if (this.cHa.compareToIgnoreCase(cGU) == 0) {
                this.cHa = cGU;
            } else if (this.cHa.compareToIgnoreCase(cGV) == 0) {
                this.cHa = cGV;
            } else if (this.cHa.compareToIgnoreCase(cGW) == 0) {
                this.cHa = cGW;
            } else if (this.cHa.compareToIgnoreCase(cGX) == 0) {
                this.cHa = cGX;
            } else if (this.cHa.compareToIgnoreCase(cGY) == 0) {
                this.cHa = cGY;
            }
        }
    }

    public SFGUID jP() {
        return this.cGZ;
    }

    public String TK() {
        return this.cV;
    }

    public SFGUID TL() {
        return this.Uk;
    }

    public boolean isComplete() {
        return this.cHe == this.cHd || this.cHe < 0;
    }

    public void b(evz evz2) {
        this.cHd = evz2.aJk();
        if (this.FO == 42 && (this.cHa.equals(cGW) && evz2.rH(4) || this.cHa.equals(cGX) && evz2.rH(8) || this.cHa.equals(cGY) && evz2.rH(16))) {
            this.cHe = -1;
        }
    }

    public void c(cbz cbz2) {
        switch (cbz2.dxa) {
            case 1: {
                this.cHf = this.b(cbz2.dwZ);
                this.cHe |= 1;
                if (this.FO == 41) {
                    this.cHg = this.d(this.cHf);
                    break;
                }
                this.c(this.cHf);
                break;
            }
            case 2: {
                this.cHh = this.b(cbz2.dwZ);
                this.cHe |= 2;
                if (this.FO == 41) {
                    this.cHi = this.d(this.cHh);
                    break;
                }
                this.c(this.cHh);
                break;
            }
            case 5: {
                this.cHj = this.b(cbz2.dwZ);
                this.cHe |= 4;
                if (this.FO == 41) {
                    this.cHk = this.d(this.cHj);
                    break;
                }
                this.c(this.cHj);
                break;
            }
            case 3: {
                this.cHl = this.b(cbz2.dwZ);
                this.cHe |= 8;
                if (this.FO == 41) {
                    this.cHm = this.d(this.cHl);
                    break;
                }
                this.c(this.cHl);
                break;
            }
            case 4: {
                this.cHn = this.b(cbz2.dwZ);
                this.cHe |= 0x10;
                if (this.FO == 41) {
                    this.cHo = this.d(this.cHn);
                    break;
                }
                this.c(this.cHn);
                break;
            }
            default: {
                dkh.c(5, "SFCommandInventoryListPlayerValues", "update() : Unhandled inventory-type message received! InventoryType: " + cbz2.dxa);
                assert (false);
                return;
            }
        }
    }

    private dij[] b(dij[] dijArray) {
        Map map2 = kvs.cgz();
        for (int i2 = 0; i2 < dijArray.length; ++i2) {
            if (map2.containsKey(dijArray[i2].ResourceType)) {
                ((dij)map2.get((Object)Integer.valueOf((int)dijArray[i2].ResourceType))).jW += dijArray[i2].jW;
                continue;
            }
            map2.put(dijArray[i2].ResourceType, dijArray[i2]);
        }
        return map2.values().toArray(new dij[map2.size()]);
    }

    private void c(dij[] dijArray) {
        dux dux2 = hsj.bvJ();
        boolean bl2 = false;
        int n2 = dijArray.length - 1;
        while (!bl2) {
            bl2 = true;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (dux2.getName(dijArray[i2].ResourceType).compareTo(dux2.getName(dijArray[i2 + 1].ResourceType)) <= 0) continue;
                dij dij2 = dijArray[i2];
                dijArray[i2] = dijArray[i2 + 1];
                dijArray[i2 + 1] = dij2;
                bl2 = false;
            }
            --n2;
        }
    }

    private int d(dij[] dijArray) {
        for (int i2 = 0; i2 < dijArray.length; ++i2) {
            if (dijArray[i2].ResourceType != this.cHc) continue;
            return i2;
        }
        return -1;
    }

    public String[] jQ() {
        int n2;
        int n3 = 0;
        String[] stringArray = null;
        String string = "";
        for (n2 = 0; n2 < 50; ++n2) {
            string = string + "=";
        }
        if (this.isComplete()) {
            switch (this.FO) {
                case 41: {
                    Set set = kvs.cgA();
                    if (this.cHg >= 0) {
                        set.add("- Backpack: x" + this.cHf[this.cHg].jW);
                    }
                    if (this.cHi >= 0) {
                        set.add("- Bank: x" + this.cHh[this.cHi].jW);
                    }
                    if (this.cHk >= 0) {
                        set.add("- Clan Vault: x" + this.cHj[this.cHk].jW);
                    }
                    if (this.cHm >= 0) {
                        set.add("- House Vault: x" + this.cHl[this.cHm].jW);
                    }
                    if (this.cHo >= 0) {
                        set.add("- House Vendor: x" + this.cHn[this.cHo].jW);
                    }
                    if (set.isEmpty()) {
                        stringArray = new String[1];
                        stringArray[n3++] = "Search item, '" + this.cHb + "', was not found in any of the player, '" + this.cV + "', inventories!";
                        break;
                    }
                    stringArray = new String[set.size() + 3];
                    stringArray[n3++] = string;
                    stringArray[n3++] = "Search item, '" + this.cHb + "', was found in the following player, '" + this.cV + "', inventor" + (set.size() > 1 ? "ies" : "y") + ":";
                    for (String string2 : set) {
                        stringArray[n3++] = string2;
                    }
                    stringArray[n3++] = string;
                    break;
                }
                case 42: {
                    if (this.cHa.equals(cGW) && (this.cHd & 4) == 0) {
                        stringArray = new String[1];
                        stringArray[n3++] = "The player, '" + this.cV + "', is not part of a clan, so does not have a clan vault to list!";
                        break;
                    }
                    if (this.cHa.equals(cGX) && (this.cHd & 8) == 0) {
                        stringArray = new String[1];
                        stringArray[n3++] = "The player, '" + this.cV + "', does not own a house vault, so its contents cannot be listed!";
                        break;
                    }
                    if (this.cHa.equals(cGY) && (this.cHd & 0x10) == 0) {
                        stringArray = new String[1];
                        stringArray[n3++] = "The player, '" + this.cV + "', does not have a house vendor, so its contents cannot be listed!";
                        break;
                    }
                    n2 = (this.cHa.equals(cGT) || this.cHa.equals(cGU)) && (this.cHe & 1) != 0 ? 1 : 0;
                    boolean bl2 = (this.cHa.equals(cGT) || this.cHa.equals(cGV)) && (this.cHe & 2) != 0;
                    boolean bl3 = (this.cHa.equals(cGT) || this.cHa.equals(cGW)) && (this.cHe & 4) != 0;
                    boolean bl4 = (this.cHa.equals(cGT) || this.cHa.equals(cGX)) && (this.cHe & 8) != 0;
                    boolean bl5 = (this.cHa.equals(cGT) || this.cHa.equals(cGY)) && (this.cHe & 0x10) != 0;
                    int n4 = 0;
                    if (n2 != 0) {
                        n4 += this.cHf.length + 1;
                    }
                    if (bl2) {
                        n4 += this.cHh.length + 1;
                    }
                    if (bl3) {
                        n4 += this.cHj.length + 1;
                    }
                    if (bl4) {
                        n4 += this.cHl.length + 1;
                    }
                    if (bl5) {
                        n4 += this.cHn.length + 1;
                    }
                    if (this.cHa.equals(cGT) && n4 > 2000) {
                        stringArray = new String[3];
                        stringArray[n3++] = "Player, '" + this.cV + "', has too many items, " + n4 + ", in their inventories to list in one go!";
                        stringArray[n3++] = "Please use the source inventory parameter to reduce the output list size, by limiting results to a single inventory's contents...";
                        stringArray[n3++] = "- Valid parameter values: 'all', 'backpack', 'bank', 'clanvault', 'housevault' or 'housevendor'!";
                        break;
                    }
                    dux dux2 = hsj.bvJ();
                    stringArray = new String[n4 + 3];
                    stringArray[n3++] = string;
                    stringArray[n3++] = "Player, '" + this.cV + "', Inventory List:";
                    if (n2 != 0) {
                        stringArray[n3++] = "Backpack Contents..." + (this.cHf.length == 0 ? " Backpack is empty!" : "");
                        for (dij dij2 : this.cHf) {
                            stringArray[n3++] = "- " + dux2.getName(dij2.ResourceType) + " x" + dij2.jW;
                        }
                    }
                    if (bl2) {
                        stringArray[n3++] = "Bank Contents..." + (this.cHh.length == 0 ? " Bank is empty!" : "");
                        for (dij dij2 : this.cHh) {
                            stringArray[n3++] = "- " + dux2.getName(dij2.ResourceType) + " x" + dij2.jW;
                        }
                    }
                    if (bl3) {
                        stringArray[n3++] = "Clan Vault Contents..." + (this.cHj.length == 0 ? " Clan vault is empty!" : "");
                        for (dij dij2 : this.cHj) {
                            stringArray[n3++] = "- " + dux2.getName(dij2.ResourceType) + " x" + dij2.jW;
                        }
                    }
                    if (bl4) {
                        stringArray[n3++] = "House Vault Contents..." + (this.cHl.length == 0 ? " House vault is empty!" : "");
                        for (dij dij2 : this.cHl) {
                            stringArray[n3++] = "- " + dux2.getName(dij2.ResourceType) + " x" + dij2.jW;
                        }
                    }
                    if (bl5) {
                        stringArray[n3++] = "House Vendor Contents..." + (this.cHn.length == 0 ? " House vendor is empty!" : "");
                        for (dij dij2 : this.cHn) {
                            stringArray[n3++] = "- " + dux2.getName(dij2.ResourceType) + " x" + dij2.jW;
                        }
                    }
                    stringArray[n3++] = string;
                    break;
                }
            }
        } else {
            stringArray = new String[4];
            stringArray[n3++] = string;
            stringArray[n3++] = "Player, '" + this.cV + "', inventory " + (this.FO == 41 ? "query, for item, '" + this.cHb + "':" : "list of " + this.cHa + " inventor" + (this.cHa.equals(cGT) ? "ies" : "y") + ":");
            stringArray[n3++] = "*Results Unknown*";
            stringArray[n3++] = string;
        }
        return stringArray;
    }

    public String toString() {
        return "Inventory List Values for '" + this.cV + " - OperationType: " + this.FO + ", Complete: " + this.isComplete();
    }
}

