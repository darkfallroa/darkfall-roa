// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class cty {
    public static final String rjj = "all";
    public static final String rjk = "backpack";
    public static final String rjl = "bank";
    public static final String rjm = "clanvault";
    public static final String rjn = "housevault";
    public static final String rjo = "housevendor";
    private SFGUID rjp = null;
    private String dqb = null;
    private SFGUID dqd = null;
    private int rjq = -1;
    private String rjr = null;
    private String rjs = null;
    private int rjt = -1;
    private int rju = 0;
    private int rjv = 0;
    private cdj[] rjw = null;
    private int rjx = -1;
    private cdj[] rjy = null;
    private int rjz = -1;
    private cdj[] rka = null;
    private int rkb = -1;
    private cdj[] rkc = null;
    private int rkd = -1;
    private cdj[] rke = null;
    private int rkf = -1;

    public cty(feg feg2, gee gee2) {
        this.rjp = feg2.aej();
        this.dqb = gee2.aiww[0].aai;
        this.dqd = gee2.aiww[0].fac;
        this.rjq = feg2.rjq;
        if (this.rjq == 41) {
            this.rjs = feg2.agzy;
            this.rjt = SFGamelogicInfo.sby().arm(this.rjs);
        } else if (this.rjq == 42) {
            String string = this.rjr = feg2.agzy == null ? rjj : feg2.agzy;
            if (this.rjr.compareToIgnoreCase(rjj) == 0) {
                this.rjr = rjj;
            } else if (this.rjr.compareToIgnoreCase(rjk) == 0) {
                this.rjr = rjk;
            } else if (this.rjr.compareToIgnoreCase(rjl) == 0) {
                this.rjr = rjl;
            } else if (this.rjr.compareToIgnoreCase(rjm) == 0) {
                this.rjr = rjm;
            } else if (this.rjr.compareToIgnoreCase(rjn) == 0) {
                this.rjr = rjn;
            } else if (this.rjr.compareToIgnoreCase(rjo) == 0) {
                this.rjr = rjo;
            }
        }
    }

    public SFGUID hcy() {
        return this.rjp;
    }

    public String hdk() {
        return this.dqb;
    }

    public SFGUID hdl() {
        return this.dqd;
    }

    public boolean hda() {
        return this.rjv == this.rju || this.rjv < 0;
    }

    public void aaa(fxg fxg2) {
        this.rju = fxg2.lem();
        if (this.rjq == 42 && (this.rjr.equals(rjm) && fxg2.cpe(4) || this.rjr.equals(rjn) && fxg2.cpe(8) || this.rjr.equals(rjo) && fxg2.cpe(16))) {
            this.rjv = -1;
        }
    }

    public void aac(gbs gbs2) {
        switch (gbs2.aisb) {
            case 1: {
                this.rjw = this.aab(gbs2.aisa);
                this.rjv |= 1;
                if (this.rjq == 41) {
                    this.rjx = this.aad(this.rjw);
                    break;
                }
                this.aac(this.rjw);
                break;
            }
            case 2: {
                this.rjy = this.aab(gbs2.aisa);
                this.rjv |= 2;
                if (this.rjq == 41) {
                    this.rjz = this.aad(this.rjy);
                    break;
                }
                this.aac(this.rjy);
                break;
            }
            case 6: {
                this.rjy = this.aab(gbs2.aisa);
                this.rjv |= 2;
                if (this.rjq == 41) {
                    this.rjz = this.aad(this.rjy);
                    break;
                }
                this.aac(this.rjy);
                break;
            }
            case 5: {
                this.rka = this.aab(gbs2.aisa);
                this.rjv |= 4;
                if (this.rjq == 41) {
                    this.rkb = this.aad(this.rka);
                    break;
                }
                this.aac(this.rka);
                break;
            }
            case 3: {
                this.rkc = this.aab(gbs2.aisa);
                this.rjv |= 8;
                if (this.rjq == 41) {
                    this.rkd = this.aad(this.rkc);
                    break;
                }
                this.aac(this.rkc);
                break;
            }
            case 4: {
                this.rke = this.aab(gbs2.aisa);
                this.rjv |= 0x10;
                if (this.rjq == 41) {
                    this.rkf = this.aad(this.rke);
                    break;
                }
                this.aac(this.rke);
                break;
            }
            default: {
                nhv.aav(5, "SFCommandInventoryListPlayerValues", "update() : Unhandled inventory-type message received! InventoryType: " + gbs2.aisb);
                assert (false);
                return;
            }
        }
    }

    private cdj[] aab(cdj[] cdjArray) {
        Map map2 = ner.rzk();
        for (int i = 0; i < cdjArray.length; ++i) {
            if (map2.containsKey(cdjArray[i].ResourceType)) {
                ((cdj)map2.get((Object)Integer.valueOf((int)cdjArray[i].ResourceType))).gjm += cdjArray[i].gjm;
                continue;
            }
            map2.put(cdjArray[i].ResourceType, cdjArray[i]);
        }
        return map2.values().toArray(new cdj[map2.size()]);
    }

    private void aac(cdj[] cdjArray) {
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        boolean bl = false;
        int n = cdjArray.length - 1;
        while (!bl) {
            bl = true;
            for (int i = 0; i < n; ++i) {
                if (sFListItemTree.dww(cdjArray[i].ResourceType).compareTo(sFListItemTree.dww(cdjArray[i + 1].ResourceType)) <= 0) continue;
                cdj cdj2 = cdjArray[i];
                cdjArray[i] = cdjArray[i + 1];
                cdjArray[i + 1] = cdj2;
                bl = false;
            }
            --n;
        }
    }

    private int aad(cdj[] cdjArray) {
        for (int i = 0; i < cdjArray.length; ++i) {
            if (cdjArray[i].ResourceType != this.rjt) continue;
            return i;
        }
        return -1;
    }

    public String[] hdb() {
        int n;
        int n2 = 0;
        String[] stringArray = null;
        Object object = "";
        for (n = 0; n < 50; ++n) {
            object = (String)object + "=";
        }
        if (this.hda()) {
            switch (this.rjq) {
                case 41: {
                    Set set2 = ner.rzl();
                    if (this.rjx >= 0) {
                        set2.add("- Backpack: x" + this.rjw[this.rjx].gjm);
                    }
                    if (this.rjz >= 0) {
                        set2.add("- Bank: x" + this.rjy[this.rjz].gjm);
                    }
                    if (this.rkb >= 0) {
                        set2.add("- Clan Vault: x" + this.rka[this.rkb].gjm);
                    }
                    if (this.rkd >= 0) {
                        set2.add("- House Vault: x" + this.rkc[this.rkd].gjm);
                    }
                    if (this.rkf >= 0) {
                        set2.add("- House Vendor: x" + this.rke[this.rkf].gjm);
                    }
                    if (set2.isEmpty()) {
                        stringArray = new String[1];
                        stringArray[n2++] = "Search item, '" + this.rjs + "', was not found in any of the player, '" + this.dqb + "', inventories!";
                        break;
                    }
                    stringArray = new String[set2.size() + 3];
                    stringArray[n2++] = object;
                    stringArray[n2++] = "Search item, '" + this.rjs + "', was found in the following player, '" + this.dqb + "', inventor" + (set2.size() > 1 ? "ies" : "y") + ":";
                    for (String string : set2) {
                        stringArray[n2++] = string;
                    }
                    stringArray[n2++] = object;
                    break;
                }
                case 42: {
                    if (this.rjr.equals(rjm) && (this.rju & 4) == 0) {
                        stringArray = new String[1];
                        stringArray[n2++] = "The player, '" + this.dqb + "', is not part of a clan, so does not have a clan vault to list!";
                        break;
                    }
                    if (this.rjr.equals(rjn) && (this.rju & 8) == 0) {
                        stringArray = new String[1];
                        stringArray[n2++] = "The player, '" + this.dqb + "', does not own a house vault, so its contents cannot be listed!";
                        break;
                    }
                    if (this.rjr.equals(rjo) && (this.rju & 0x10) == 0) {
                        stringArray = new String[1];
                        stringArray[n2++] = "The player, '" + this.dqb + "', does not have a house vendor, so its contents cannot be listed!";
                        break;
                    }
                    n = (this.rjr.equals(rjj) || this.rjr.equals(rjk)) && (this.rjv & 1) != 0 ? 1 : 0;
                    boolean bl = (this.rjr.equals(rjj) || this.rjr.equals(rjl)) && (this.rjv & 2) != 0;
                    boolean bl2 = (this.rjr.equals(rjj) || this.rjr.equals(rjm)) && (this.rjv & 4) != 0;
                    boolean bl3 = (this.rjr.equals(rjj) || this.rjr.equals(rjn)) && (this.rjv & 8) != 0;
                    boolean bl4 = (this.rjr.equals(rjj) || this.rjr.equals(rjo)) && (this.rjv & 0x10) != 0;
                    int n3 = 0;
                    if (n != 0) {
                        n3 += this.rjw.length + 1;
                    }
                    if (bl) {
                        n3 += this.rjy.length + 1;
                    }
                    if (bl2) {
                        n3 += this.rka.length + 1;
                    }
                    if (bl3) {
                        n3 += this.rkc.length + 1;
                    }
                    if (bl4) {
                        n3 += this.rke.length + 1;
                    }
                    if (this.rjr.equals(rjj) && n3 > 2000) {
                        stringArray = new String[3];
                        stringArray[n2++] = "Player, '" + this.dqb + "', has too many items, " + n3 + ", in their inventories to list in one go!";
                        stringArray[n2++] = "Please use the source inventory parameter to reduce the output list size, by limiting results to a single inventory's contents...";
                        stringArray[n2++] = "- Valid parameter values: 'all', 'backpack', 'bank', 'clanvault', 'housevault' or 'housevendor'!";
                        break;
                    }
                    SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
                    stringArray = new String[n3 + 3];
                    stringArray[n2++] = object;
                    stringArray[n2++] = "Player, '" + this.dqb + "', Inventory List:";
                    if (n != 0) {
                        stringArray[n2++] = "Backpack Contents..." + (this.rjw.length == 0 ? " Backpack is empty!" : "");
                        for (cdj cdj2 : this.rjw) {
                            stringArray[n2++] = "- " + sFListItemTree.dww(cdj2.ResourceType) + " x" + cdj2.gjm;
                        }
                    }
                    if (bl) {
                        stringArray[n2++] = "Bank Contents..." + (this.rjy.length == 0 ? " Bank is empty!" : "");
                        for (cdj cdj2 : this.rjy) {
                            stringArray[n2++] = "- " + sFListItemTree.dww(cdj2.ResourceType) + " x" + cdj2.gjm;
                        }
                    }
                    if (bl2) {
                        stringArray[n2++] = "Clan Vault Contents..." + (this.rka.length == 0 ? " Clan vault is empty!" : "");
                        for (cdj cdj2 : this.rka) {
                            stringArray[n2++] = "- " + sFListItemTree.dww(cdj2.ResourceType) + " x" + cdj2.gjm;
                        }
                    }
                    if (bl3) {
                        stringArray[n2++] = "House Vault Contents..." + (this.rkc.length == 0 ? " House vault is empty!" : "");
                        for (cdj cdj2 : this.rkc) {
                            stringArray[n2++] = "- " + sFListItemTree.dww(cdj2.ResourceType) + " x" + cdj2.gjm;
                        }
                    }
                    if (bl4) {
                        stringArray[n2++] = "House Vendor Contents..." + (this.rke.length == 0 ? " House vendor is empty!" : "");
                        for (cdj cdj2 : this.rke) {
                            stringArray[n2++] = "- " + sFListItemTree.dww(cdj2.ResourceType) + " x" + cdj2.gjm;
                        }
                    }
                    stringArray[n2++] = object;
                    break;
                }
            }
        } else {
            stringArray = new String[4];
            stringArray[n2++] = object;
            stringArray[n2++] = "Player, '" + this.dqb + "', inventory " + (this.rjq == 41 ? "query, for item, '" + this.rjs + "':" : "list of " + this.rjr + " inventor" + (this.rjr.equals(rjj) ? "ies" : "y") + ":");
            stringArray[n2++] = "*Results Unknown*";
            stringArray[n2++] = object;
        }
        return stringArray;
    }

    public String toString() {
        return "Inventory List Values for '" + this.dqb + " - OperationType: " + this.rjq + ", Complete: " + this.hda();
    }
}

