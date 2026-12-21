// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ItemStateTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class cea {
    private final cdb opw;
    private static SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public cea(cdb cdb2) {
        this.opw = cdb2;
    }

    public final cey bcg(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFInventoryQueryManager", "findAllResources() ResourceType is invalid.");
            return null;
        }
        cey cey2 = new cey();
        cey2.att(this.opw.getGUID());
        cey2.aai(n);
        int n2 = 0;
        for (cem cem2 : this.opw.fmi().fqr().values()) {
            assert (cem2.frw() != null);
            assert (cem2.frw().getGUID() != null);
            if (!(cem2.frw() instanceof cdi)) continue;
            cdi cdi2 = (cdi)cem2.frw();
            assert (cdi2.byd() > 0);
            if (cdi2.dpb() || !ResourceTree.adz(cdi2.getResourceType(), cey2.getResourceType()) || this.opw.fmo() && !this.opw.fmj().aso(cdi2.getGUID())) continue;
            cey2.aah(cdi2.fnr());
            n2 += cdi2.byd();
        }
        cey2.akx(n2);
        return cey2;
    }

    public final boolean acv(int n, int n2) {
        if (n <= 0) {
            nhv.aav(5, "SFInventoryQueryManager", "findAndRemoveResource() ResourceType is invalid.");
            return false;
        }
        if (n2 <= 0) {
            nhv.aav(5, "SFInventoryQueryManager", "findAndRemoveResource() Quantity is invalid.");
            return false;
        }
        cey cey2 = this.aaa(n, n2, SFInventoryConstants$ItemStateTypes.ITEM_DETACHED, false);
        if (cey2 == null) {
            nhv.aav(5, "SFInventoryQueryManager", "findAndRemoveResource() ResourceQueryInfo is null for resource '" + ResourceTree.dww(n) + "'");
            return false;
        }
        assert (cey2.byd() >= n2);
        assert (cey2.fqw() != null);
        cec cec2 = (cec)this.opw;
        cej[] cejArray = cey2.fqw();
        int n3 = cejArray.length;
        for (int i = 0; i < n3; ++i) {
            if (SFResourceConstants.buv(cey2.getResourceType())) {
                if (n2 > cejArray[i].gjm) {
                    cec2.abk(cejArray[i].GUID, cejArray[i].gjm);
                    n2 -= cejArray[i].gjm;
                    continue;
                }
                cec2.abk(cejArray[i].GUID, n2);
                n2 -= n2;
                continue;
            }
            assert (cejArray[i].gjm == 1);
            boolean bl = cec2.atc(cejArray[i].GUID);
            assert (bl) : cejArray[i];
            n2 -= cejArray[i].gjm;
        }
        return n2 <= 0;
    }

    public final cdi bch(int n) {
        assert (n > 0);
        for (cem cem2 : this.opw.fmi().fqr().values()) {
            cdi cdi2;
            if (!(cem2.frw() instanceof cdi) || (cdi2 = (cdi)cem2.frw()).getResourceType() != n || cdi2.dpb() || !cdi2.fnz() || this.opw.fmj() != null && !this.opw.fmj().aso(cdi2.getGUID()) || cdi2.wvv() != SFResourceConstants.acu(n, true)) continue;
            return cdi2;
        }
        return null;
    }

    public final cdi bci(int n) {
        assert (n > 0);
        for (cem cem2 : this.opw.fmi().fqr().values()) {
            cdi cdi2;
            if (!(cem2.frw() instanceof cdi) || (cdi2 = (cdi)cem2.frw()).getResourceType() != n || cdi2.dpb() || this.opw.fmj() != null && !this.opw.fmj().aso(cdi2.getGUID())) continue;
            return cdi2;
        }
        return null;
    }

    public final cdi ata(SFGUID sFGUID) {
        if (sFGUID != null) {
            for (cem cem2 : this.opw.fmi().fqr().values()) {
                if (!(cem2.frw() instanceof cdi)) continue;
                cdi cdi2 = (cdi)cem2.frw();
                if (!SFGamelogicInfo.sby().adz(cdi2.getResourceType(), SFResourceConstants.ukc) || cdi2.dpb() || this.opw.fmj() != null && !this.opw.fmj().aso(cdi2.getGUID()) || cdi2.cbp() != sFGUID) continue;
                return cdi2;
            }
        }
        return null;
    }

    public final cdi aaa(SFGUID sFGUID, int n, int n2, boolean bl) {
        assert (sFGUID != null);
        assert (n > 0);
        cem cem2 = this.opw.fmi().atn(sFGUID);
        if (cem2 == null) {
            nhv.aav(5, "SFInventoryQueryManager", "findInventoryItemInContainer() Could not find containeritem " + String.valueOf(sFGUID));
            return null;
        }
        if (cem2.frx()) {
            for (cem cem3 : cem2.frv()) {
                if (!(cem3.frw() instanceof cdi)) continue;
                cdi cdi2 = (cdi)cem3.frw();
                boolean bl2 = cdi2.wvv();
                if (cdi2.getResourceType() != n || cdi2.fnm() != n2 && !SFResourceConstants.fdq(n) || !cdi2.fnz() || cdi2.dpb() && cdi2.fnn() != SFPaperdollConstants$LayerTypes.LAYER_AMMUNITION && cdi2.fnn() != SFPaperdollConstants$LayerTypes.LAYER_WEAPON || bl2 != SFResourceConstants.acu(n, bl) || this.opw.fmj() != null && !this.opw.fmj().aso(cdi2.getGUID())) continue;
                return cdi2;
            }
        }
        return null;
    }

    public final int aak(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        cew cew2 = this.opw.fmi().frg();
        if (cew2 == null) {
            nhv.aav(5, "SFInventoryQueryManager", "getAttachedItemResourceType() PaperdollContainer was not found in inventory " + String.valueOf(this.opw.getGUID()));
            return -1;
        }
        assert (cew2.fqo() != null);
        if (cew2.fqo().frx()) {
            List list = cew2.fqo().frv();
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                cem cem2 = (cem)list.get(i);
                assert (cem2.frw() != null);
                assert (cem2.frw() instanceof cdi);
                cdi cdi2 = (cdi)cem2.frw();
                if (!cdi2.dpb() || cdi2.fnn() != sFPaperdollConstants$LayerTypes) continue;
                return cdi2.getResourceType();
            }
        }
        return -1;
    }

    public final int bcj(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFInventoryQueryManager", "getResourceInstanceCount() ResourceType is invalid.");
            return 0;
        }
        int n2 = 0;
        for (cem cem2 : this.opw.fmi().fqr().values()) {
            cdi cdi2;
            assert (cem2.frw() != null);
            assert (cem2.frw().getGUID() != null);
            if (!(cem2.frw() instanceof cdi) || (cdi2 = (cdi)cem2.frw()).getResourceType() != n) continue;
            ++n2;
        }
        return n2;
    }

    public final int atb(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.aav(5, "SFInventoryQueryManager", "getResourceCount() ItemGUID is null.");
            return 0;
        }
        cdi cdi2 = null;
        cdi2 = this.opw instanceof cdc ? ((cdc)this.opw).ase(sFGUID) : ((cec)this.opw).ase(sFGUID);
        if (cdi2 == null) {
            nhv.aav(5, "SFInventoryQueryManager", "getResourceCount() Could not find item " + String.valueOf(sFGUID));
            return 0;
        }
        return this.bcj(cdi2.getResourceType());
    }

    public final int bck(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFInventoryQueryManager", "getResourceCount() ResourceType is invalid.");
            return 0;
        }
        return this.aaa(n, false, false);
    }

    public final int aai(int n, boolean bl) {
        if (n <= 0) {
            nhv.aav(5, "SFInventoryQueryManager", "getResourceCount() ResourceType is invalid.");
            return 0;
        }
        return this.aaa(n, bl, false);
    }

    public final int aaa(int n, boolean bl, boolean bl2) {
        Object object;
        if (n <= 0) {
            nhv.aav(5, "SFInventoryQueryManager", "getResourceQuantityCount() ResourceType is invalid.");
            return 0;
        }
        if (n == SFResourceConstants.ukv && this.opw.fmd() instanceof css && !bl2 && this.opw.fme() != null) {
            return this.opw.fme().oso.intValue();
        }
        int n2 = 0;
        Object object2 = this.opw.fmi().fqr().values().iterator();
        while (object2.hasNext()) {
            object = (cem)object2.next();
            assert (((cem)object).frw() != null);
            assert (((cem)object).frw().getGUID() != null);
            if (!(((cem)object).frw() instanceof cdi)) continue;
            cdi cdi2 = (cdi)((cem)object).frw();
            assert (cdi2.byd() > 0);
            if (bl) {
                if (!ResourceTree.adz(cdi2.getResourceType(), n)) continue;
                n2 += cdi2.byd();
                continue;
            }
            if (cdi2.getResourceType() != n) continue;
            n2 += cdi2.byd();
        }
        if (n == SFResourceConstants.ukv && !bl2 && this.opw.fmd() instanceof cuu && (object2 = ((cuu)this.opw.fmd()).gvx().adl(4096)) != null) {
            try {
                object = new BigDecimal(((agi)object2).aqc());
            }
            catch (NumberFormatException numberFormatException) {
                object = new BigDecimal("0");
            }
            n2 += ((BigDecimal)object).intValue();
        }
        return n2;
    }

    public final int fqb() {
        int n = 0;
        for (cem cem2 : this.opw.fmi().fqr().values()) {
            assert (cem2.frw() != null);
            assert (cem2.frw().getGUID() != null);
            if (!(cem2.frw() instanceof cdi)) continue;
            cdi cdi2 = (cdi)cem2.frw();
            assert (cdi2.byd() > 0);
            n += cdi2.byd();
        }
        return n;
    }

    public final cey[] aaa(ddz[] ddzArray, SFInventoryConstants$ItemStateTypes sFInventoryConstants$ItemStateTypes, boolean bl, int n) {
        if (ddzArray == null || ddzArray.length == 0) {
            nhv.aav(5, "SFInventoryQueryManager", "performIngredientQueries() Ingredients array is null or empty.");
            return null;
        }
        if (sFInventoryConstants$ItemStateTypes == null) {
            nhv.aav(5, "SFInventoryQueryManager", "performIngredientQueries() ItemStateType is null.");
            return null;
        }
        cey[] ceyArray = new cey[ddzArray.length];
        ArrayList arrayList = ner.rzj();
        boolean bl2 = false;
        int n2 = ddzArray.length;
        for (int i = 0; i < n2; ++i) {
            ceyArray[i] = this.aaa(ddzArray[i].ResourceType, ddzArray[i].gjm * n, sFInventoryConstants$ItemStateTypes, arrayList);
            if (ceyArray[i] == null) {
                bl2 = true;
                continue;
            }
            cej[] cejArray = ceyArray[i].fqw();
            int n3 = cejArray.length;
            for (int j = 0; j < n3; ++j) {
                arrayList.add(cejArray[j].GUID);
            }
        }
        if (bl) {
            if (bl2) {
                nhv.aav(5, "SFInventoryQueryManager", "performIngredientQueries() Items can't be locked because one or more queries failed.");
            } else if (!this.aaa(ceyArray)) {
                nhv.aav(5, "SFInventoryQueryManager", "performIngredientQueries() Failed to lock all items.");
            }
        }
        return ceyArray;
    }

    public final cey[] aaa(int[] nArray, int[] nArray2, SFInventoryConstants$ItemStateTypes sFInventoryConstants$ItemStateTypes, boolean bl) {
        if (nArray == null || nArray.length == 0) {
            nhv.aav(5, "SFInventoryQueryManager", "performResourceQueries() ResourceTypes array is null or empty.");
            return null;
        }
        if (nArray2 == null || nArray2.length == 0) {
            nhv.aav(5, "SFInventoryQueryManager", "performResourceQueries() Quantities array is null or empty.");
            return null;
        }
        if (nArray.length != nArray2.length) {
            nhv.aav(5, "SFInventoryQueryManager", "performResourceQueries() ResourceTypes array and Quantities array have different length.");
            return null;
        }
        if (sFInventoryConstants$ItemStateTypes == null) {
            nhv.aav(5, "SFInventoryQueryManager", "performResourceQueries() ItemStateType is null.");
            return null;
        }
        cey[] ceyArray = new cey[nArray.length];
        ArrayList arrayList = ner.rzj();
        boolean bl2 = false;
        int n = nArray.length;
        for (int i = 0; i < n; ++i) {
            ceyArray[i] = this.aaa(nArray[i], nArray2[i], sFInventoryConstants$ItemStateTypes, arrayList);
            if (ceyArray[i] == null) {
                bl2 = true;
                continue;
            }
            cej[] cejArray = ceyArray[i].fqw();
            for (int j = 0; j < cejArray.length; ++j) {
                arrayList.add(cejArray[j].GUID);
            }
        }
        if (bl && !bl2 && !this.aaa(ceyArray)) {
            nhv.aav(5, "SFInventoryQueryManager", "performResourceQueries() Failed to lock all items.");
        }
        return ceyArray;
    }

    public final cey aaa(int n, int n2, SFInventoryConstants$ItemStateTypes sFInventoryConstants$ItemStateTypes, boolean bl) {
        if (n <= 0) {
            nhv.aav(5, "SFInventoryQueryManager", "performResourceQuery() ResourceType is invalid.");
            return null;
        }
        if (n2 <= 0) {
            nhv.aav(5, "SFInventoryQueryManager", "performResourceQuery() Quantity is invalid.");
            return null;
        }
        if (sFInventoryConstants$ItemStateTypes == null) {
            nhv.aav(5, "SFInventoryQueryManager", "performResourceQuery() ItemStateType is null.");
            return null;
        }
        ArrayList arrayList = ner.dwb(0);
        cey cey2 = this.aaa(n, n2, sFInventoryConstants$ItemStateTypes, arrayList);
        if (cey2 == null) {
            return null;
        }
        if (bl && !this.aab(cey2)) {
            nhv.aav(5, "SFInventoryQueryManager", "performResourceQuery() Failed to lock all items.");
            this.aaa(cey2);
        }
        return cey2;
    }

    public final boolean aao(Map map2) {
        if (!(this.opw instanceof cec)) {
            return false;
        }
        if (this.opw.fmi().fqr().isEmpty()) {
            return true;
        }
        cec cec2 = (cec)this.opw;
        Integer n = null;
        Integer n2 = null;
        int n3 = -1;
        Map map3 = ner.rzk();
        ArrayList arrayList = ner.rzj();
        for (cem object : this.opw.fmi().fqr().values()) {
            if (object == null || object.frw() == null || object.frw().getGUID() == null) {
                assert (false) : "ItemNode is NULL";
                continue;
            }
            if (!(object.frw() instanceof cdi)) continue;
            cdi cdi2 = (cdi)object.frw();
            int n4 = cdi2.byd();
            if (n4 <= 0) {
                assert (false) : "Quantity for " + cdi2.getDisplayName() + " is " + n4;
                continue;
            }
            if (!ResourceTree.adz(cdi2.getResourceType(), SFResourceConstants.ull) || arrayList.contains(cdi2.getResourceType())) continue;
            n = cdi2.getResourceType();
            n2 = (Integer)map2.get(n);
            n3 = cec2.fmk().bck(n);
            if (n3 <= 0) {
                assert (false) : "Quantity for " + cdi2.getDisplayName() + " is " + n3;
                continue;
            }
            arrayList.add(cdi2.getResourceType());
            if (n2 == null) {
                nhv.aav(5, "SFInventoryQueryManager", "removeInvalidQuestItems() Quest Item " + n + " Is Invalid.Adding for removal " + String.valueOf(cdi2.getGUID()));
                map3.put(n, n3);
                continue;
            }
            if (n3 <= n2) continue;
            map3.put(n, n3 - n2);
        }
        for (Map.Entry entry : map3.entrySet()) {
            nhv.aav(5, "SFInventoryQueryManager", "removeInvalidQuestItems() Removing item " + String.valueOf(entry));
            boolean bl = this.acv((Integer)entry.getKey(), (Integer)entry.getValue());
            assert (bl);
        }
        return true;
    }

    private boolean aaa(cey[] ceyArray) {
        assert (ceyArray != null);
        assert (ceyArray.length > 0);
        int n = ceyArray.length;
        for (int i = 0; i < n; ++i) {
            if (this.aab(ceyArray[i])) continue;
            nhv.aav(5, "SFInventoryQueryManager", "lockItems() Could not lock all items in the resourcequeryinfo.");
            nhv.aav(5, "SFInventoryQueryManager", "lockItems() " + String.valueOf(ceyArray[i]));
            int n2 = ceyArray.length;
            for (int j = 0; j < n2; ++j) {
                this.aaa(ceyArray[j]);
            }
            return false;
        }
        return true;
    }

    private boolean aab(cey cey2) {
        assert (cey2 != null);
        assert (cey2.fqw() != null);
        assert (cey2.fqw().length > 0);
        cej[] cejArray = cey2.fqw();
        int n = cejArray.length;
        for (int i = 0; i < n; ++i) {
            ngg ngg2;
            if (cejArray[i].ResourceType == SFResourceConstants.ukv) {
                ngg2 = ((cff)this.opw.fme()).bdb(cejArray[i].gjm);
                if (ngg2 == null) {
                    return false;
                }
                cey2.aaa(ngg2);
                return true;
            }
            ngg2 = this.opw.fmj().aax(cejArray[i].GUID, true);
            if (ngg2 == null) {
                nhv.aav(5, "SFInventoryQueryManager", "lockItemsInQueryInfo() Item " + String.valueOf(cejArray[i].GUID) + " could not be locked.");
                return false;
            }
            cey2.aaa(ngg2);
        }
        return true;
    }

    private cey aaa(int n, int n2, SFInventoryConstants$ItemStateTypes sFInventoryConstants$ItemStateTypes, List list) {
        assert (n > 0);
        assert (n2 > 0);
        assert (sFInventoryConstants$ItemStateTypes != null);
        assert (list != null);
        cey cey2 = new cey();
        cey2.att(this.opw.getGUID());
        cey2.aai(n);
        cey2.akx(n2);
        if (n == SFResourceConstants.ukv && this.opw.fmg() != SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT && this.opw.fmg() != SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT2 && this.opw.fmg() != SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT3) {
            cej cej2 = this.opw.fme().bcy(n2);
            if (cej2 == null) {
                return null;
            }
            cej2.GUID = this.opw.getGUID();
            cey2.aah(cej2);
            return cey2;
        }
        int n3 = 0;
        for (cem cem2 : this.opw.fmi().fqr().values()) {
            assert (cem2.frw() != null);
            assert (cem2.frw().getGUID() != null);
            if (!(cem2.frw() instanceof cdi)) continue;
            cdi cdi2 = (cdi)cem2.frw();
            assert (cdi2.byd() > 0);
            boolean bl = false;
            switch (sFInventoryConstants$ItemStateTypes) {
                case ITEM_ATTACHED: {
                    bl = !cdi2.dpb() || !cdi2.cbl();
                    break;
                }
                case ITEM_DETACHED: {
                    boolean bl2 = ResourceTree.adz(cdi2.getResourceType(), SFResourceConstants.vaj);
                    bl = !bl2 && cdi2.dpb();
                    break;
                }
                case ITEM_UNSHEATHED: {
                    bl = cdi2.cbl();
                    break;
                }
                default: {
                    nhv.aav(5, "SFInventoryQueryManager", "performQuery() Unhandled itemstatetype provided: '" + sFInventoryConstants$ItemStateTypes.name() + "'");
                    bl = true;
                }
            }
            if (bl || list.contains(cdi2.getGUID()) || !ResourceTree.adz(cdi2.getResourceType(), cey2.getResourceType()) || this.opw.fmo() && !this.opw.fmj().aso(cdi2.getGUID())) continue;
            cey2.aah(cdi2.fnr());
            if ((n3 += cdi2.byd()) < cey2.byd()) continue;
            return cey2;
        }
        return null;
    }

    private void aaa(cey cey2) {
        assert (cey2 != null);
        assert (cey2.fqw() != null);
        assert (cey2.fqw().length > 0);
        cej[] cejArray = cey2.fqw();
        ngg[] nggArray = cey2.ftl();
        if (nggArray == null || nggArray.length == 0) {
            nhv.aav(5, "SFInventoryQueryManager", "releaseItemLocks() ItemLockIDs array is null or empty.");
            return;
        }
        if (cejArray.length != nggArray.length) {
            nhv.aav(5, "SFInventoryQueryManager", "releaseItemLocks() MISMATCHED LENGTHS ItemInfo length: " + cejArray.length + " ItemLockIDs length: " + nggArray.length);
        }
        int n = nggArray.length;
        for (int i = 0; i < n; ++i) {
            if (cejArray[i].GUID != null && nggArray[i] != null) {
                this.opw.fmj().aaa(cejArray[i].GUID, nggArray[i]);
                continue;
            }
            nhv.aav(5, "SFInventoryQueryManager", "releaseItemLocks() ItemLockIDs[" + i + "] or ItemInfos[" + i + "] array is null or empty.");
        }
    }
}

