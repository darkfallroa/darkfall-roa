// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ItemStateTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.util.SFGUID;

public class fec {
    private final kna epB;
    private static dux ResourceTree = hsj.bvJ();

    public fec(kna kna2) {
        this.epB = kna2;
    }

    public final iup sK(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFInventoryQueryManager", "findAllResources() ResourceType is invalid.");
            return null;
        }
        iup iup2 = new iup();
        iup2.kp(this.epB.getGUID());
        iup2.S(n2);
        int n3 = 0;
        for (aji aji2 : this.epB.ccW().aoX().values()) {
            assert (aji2.xA() != null);
            assert (aji2.xA().getGUID() != null);
            if (!(aji2.xA() instanceof buk)) continue;
            buk buk2 = (buk)aji2.xA();
            assert (buk2.eo() > 0);
            if (buk2.Xa() || !ResourceTree.isDescendant(buk2.br(), iup2.br()) || this.epB.isServerObject() && !this.epB.ccX().ix(buk2.getGUID())) continue;
            iup2.c(buk2.WX());
            n3 += buk2.eo();
        }
        iup2.aa(n3);
        return iup2;
    }

    public final boolean aU(int n2, int n3) {
        if (n2 <= 0) {
            dkh.c(5, "SFInventoryQueryManager", "findAndRemoveResource() ResourceType is invalid.");
            return false;
        }
        if (n3 <= 0) {
            dkh.c(5, "SFInventoryQueryManager", "findAndRemoveResource() Quantity is invalid.");
            return false;
        }
        iup iup2 = this.a(n2, n3, SFInventoryConstants$ItemStateTypes.ITEM_DETACHED, false);
        if (iup2 == null) {
            dkh.c(5, "SFInventoryQueryManager", "findAndRemoveResource() ResourceQueryInfo is null for resource '" + ResourceTree.getName(n2) + "'");
            return false;
        }
        assert (iup2.eo() >= n3);
        assert (iup2.apb() != null);
        gxu gxu2 = (gxu)this.epB;
        gkw[] gkwArray = iup2.apb();
        int n4 = gkwArray.length;
        for (int i2 = 0; i2 < n4; ++i2) {
            if (lft.Kr(iup2.br())) {
                if (n3 > gkwArray[i2].jW) {
                    gxu2.A(gkwArray[i2].GUID, gkwArray[i2].jW);
                    n3 -= gkwArray[i2].jW;
                    continue;
                }
                gxu2.A(gkwArray[i2].GUID, n3);
                n3 -= n3;
                continue;
            }
            assert (gkwArray[i2].jW == 1);
            boolean bl2 = gxu2.it(gkwArray[i2].GUID);
            assert (bl2) : gkwArray[i2];
            n3 -= gkwArray[i2].jW;
        }
        assert (n3 == 0);
        return true;
    }

    public final buk sL(int n2) {
        assert (n2 > 0);
        for (aji aji2 : this.epB.ccW().aoX().values()) {
            buk buk2;
            if (!(aji2.xA() instanceof buk) || (buk2 = (buk)aji2.xA()).br() != n2 || buk2.Xa() || this.epB.ccX() != null && !this.epB.ccX().ix(buk2.getGUID())) continue;
            return buk2;
        }
        return null;
    }

    public final buk v(SFGUID sFGUID, int n2) {
        assert (sFGUID != null);
        assert (n2 > 0);
        aji aji2 = this.epB.ccW().fp(sFGUID);
        if (aji2 == null) {
            dkh.c(5, "SFInventoryQueryManager", "findInventoryItemInContainer() Could not find containeritem " + sFGUID);
            return null;
        }
        if (aji2.xB()) {
            for (aji aji3 : aji2.xz()) {
                buk buk2;
                if (!(aji3.xA() instanceof buk) || (buk2 = (buk)aji3.xA()).br() != n2 || buk2.Xa() && buk2.zr() != SFPaperdollConstants$LayerTypes.LAYER_AMMUNITION && buk2.zr() != SFPaperdollConstants$LayerTypes.LAYER_WEAPON || this.epB.ccX() != null && !this.epB.ccX().ix(buk2.getGUID())) continue;
                return buk2;
            }
        }
        return null;
    }

    public final int b(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        ewq ewq2 = this.epB.ccW().apg();
        if (ewq2 == null) {
            dkh.c(5, "SFInventoryQueryManager", "getAttachedItemResourceType() PaperdollContainer was not found in inventory " + this.epB.getGUID());
            return -1;
        }
        assert (ewq2.bVU() != null);
        if (ewq2.bVU().xB()) {
            List list = ewq2.bVU().xz();
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                aji aji2 = (aji)list.get(i2);
                assert (aji2.xA() != null);
                assert (aji2.xA() instanceof buk);
                buk buk2 = (buk)aji2.xA();
                if (!buk2.Xa() || buk2.zr() != sFPaperdollConstants$LayerTypes) continue;
                return buk2.br();
            }
        }
        return -1;
    }

    public final int sM(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFInventoryQueryManager", "getResourceInstanceCount() ResourceType is invalid.");
            return 0;
        }
        int n3 = 0;
        for (aji aji2 : this.epB.ccW().aoX().values()) {
            buk buk2;
            assert (aji2.xA() != null);
            assert (aji2.xA().getGUID() != null);
            if (!(aji2.xA() instanceof buk) || (buk2 = (buk)aji2.xA()).br() != n2) continue;
            ++n3;
        }
        return n3;
    }

    public final int gK(SFGUID sFGUID) {
        if (sFGUID == null) {
            dkh.c(5, "SFInventoryQueryManager", "getResourceCount() ItemGUID is null.");
            return 0;
        }
        buk buk2 = null;
        buk2 = this.epB instanceof fxn ? ((fxn)this.epB).e(sFGUID) : ((gxu)this.epB).e(sFGUID);
        if (buk2 == null) {
            dkh.c(5, "SFInventoryQueryManager", "getResourceCount() Could not find item " + sFGUID);
            return 0;
        }
        return this.sM(buk2.br());
    }

    public final int sN(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFInventoryQueryManager", "getResourceCount() ResourceType is invalid.");
            return 0;
        }
        return this.u(n2, false);
    }

    public final int u(int n2, boolean bl2) {
        if (n2 <= 0) {
            dkh.c(5, "SFInventoryQueryManager", "getResourceQuantityCount() ResourceType is invalid.");
            return 0;
        }
        int n3 = 0;
        for (aji aji2 : this.epB.ccW().aoX().values()) {
            assert (aji2.xA() != null);
            assert (aji2.xA().getGUID() != null);
            if (!(aji2.xA() instanceof buk)) continue;
            buk buk2 = (buk)aji2.xA();
            assert (buk2.eo() > 0);
            if (bl2) {
                if (!ResourceTree.isDescendant(buk2.br(), n2)) continue;
                n3 += buk2.eo();
                continue;
            }
            if (buk2.br() != n2) continue;
            n3 += buk2.eo();
        }
        return n3;
    }

    public final int cwj() {
        int n2 = 0;
        for (aji aji2 : this.epB.ccW().aoX().values()) {
            assert (aji2.xA() != null);
            assert (aji2.xA().getGUID() != null);
            if (!(aji2.xA() instanceof buk)) continue;
            buk buk2 = (buk)aji2.xA();
            assert (buk2.eo() > 0);
            n2 += buk2.eo();
        }
        return n2;
    }

    public final iup[] a(hou[] houArray, SFInventoryConstants$ItemStateTypes sFInventoryConstants$ItemStateTypes, boolean bl2) {
        if (houArray == null || houArray.length == 0) {
            dkh.c(5, "SFInventoryQueryManager", "performIngredientQueries() Ingredients array is null or empty.");
            return null;
        }
        if (sFInventoryConstants$ItemStateTypes == null) {
            dkh.c(5, "SFInventoryQueryManager", "performIngredientQueries() ItemStateType is null.");
            return null;
        }
        iup[] iupArray = new iup[houArray.length];
        ArrayList arrayList = kvs.cgy();
        boolean bl3 = false;
        int n2 = houArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            iupArray[i2] = this.a(houArray[i2].ResourceType, houArray[i2].jW, sFInventoryConstants$ItemStateTypes, arrayList);
            if (iupArray[i2] == null) {
                bl3 = true;
                continue;
            }
            gkw[] gkwArray = iupArray[i2].apb();
            int n3 = gkwArray.length;
            for (int i3 = 0; i3 < n3; ++i3) {
                arrayList.add(gkwArray[i3].GUID);
            }
        }
        if (bl2) {
            if (bl3) {
                dkh.c(5, "SFInventoryQueryManager", "performIngredientQueries() Items can't be locked because one or more queries failed.");
            } else if (!this.a(iupArray)) {
                dkh.c(5, "SFInventoryQueryManager", "performIngredientQueries() Failed to lock all items.");
            }
        }
        return iupArray;
    }

    public final iup[] a(int[] nArray, int[] nArray2, SFInventoryConstants$ItemStateTypes sFInventoryConstants$ItemStateTypes, boolean bl2) {
        if (nArray == null || nArray.length == 0) {
            dkh.c(5, "SFInventoryQueryManager", "performResourceQueries() ResourceTypes array is null or empty.");
            return null;
        }
        if (nArray2 == null || nArray2.length == 0) {
            dkh.c(5, "SFInventoryQueryManager", "performResourceQueries() Quantities array is null or empty.");
            return null;
        }
        if (nArray.length != nArray2.length) {
            dkh.c(5, "SFInventoryQueryManager", "performResourceQueries() ResourceTypes array and Quantities array have different length.");
            return null;
        }
        if (sFInventoryConstants$ItemStateTypes == null) {
            dkh.c(5, "SFInventoryQueryManager", "performResourceQueries() ItemStateType is null.");
            return null;
        }
        iup[] iupArray = new iup[nArray.length];
        ArrayList arrayList = kvs.cgy();
        boolean bl3 = false;
        int n2 = nArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            iupArray[i2] = this.a(nArray[i2], nArray2[i2], sFInventoryConstants$ItemStateTypes, arrayList);
            if (iupArray[i2] == null) {
                bl3 = true;
                continue;
            }
            gkw[] gkwArray = iupArray[i2].apb();
            for (int i3 = 0; i3 < gkwArray.length; ++i3) {
                arrayList.add(gkwArray[i3].GUID);
            }
        }
        if (bl2 && !bl3 && !this.a(iupArray)) {
            dkh.c(5, "SFInventoryQueryManager", "performResourceQueries() Failed to lock all items.");
        }
        return iupArray;
    }

    public final iup a(int n2, int n3, SFInventoryConstants$ItemStateTypes sFInventoryConstants$ItemStateTypes, boolean bl2) {
        if (n2 <= 0) {
            dkh.c(5, "SFInventoryQueryManager", "performResourceQuery() ResourceType is invalid.");
            return null;
        }
        if (n3 <= 0) {
            dkh.c(5, "SFInventoryQueryManager", "performResourceQuery() Quantity is invalid.");
            return null;
        }
        if (sFInventoryConstants$ItemStateTypes == null) {
            dkh.c(5, "SFInventoryQueryManager", "performResourceQuery() ItemStateType is null.");
            return null;
        }
        ArrayList arrayList = kvs.Il(0);
        iup iup2 = this.a(n2, n3, sFInventoryConstants$ItemStateTypes, arrayList);
        if (iup2 == null) {
            return null;
        }
        if (bl2 && !this.b(iup2)) {
            dkh.c(5, "SFInventoryQueryManager", "performResourceQuery() Failed to lock all items.");
            this.a(iup2);
        }
        return iup2;
    }

    public final boolean l(Map map2) {
        if (!(this.epB instanceof gxu)) {
            return false;
        }
        if (this.epB.ccW().aoX().isEmpty()) {
            return true;
        }
        gxu gxu2 = (gxu)this.epB;
        Integer n2 = null;
        Integer n3 = null;
        int n4 = -1;
        Map map3 = kvs.cgz();
        ArrayList arrayList = kvs.cgy();
        for (aji object : this.epB.ccW().aoX().values()) {
            if (object == null || object.xA() == null || object.xA().getGUID() == null) {
                assert (false) : "ItemNode is NULL";
                continue;
            }
            if (!(object.xA() instanceof buk)) continue;
            buk buk2 = (buk)object.xA();
            int n5 = buk2.eo();
            if (n5 <= 0) {
                assert (false) : "Quantity for " + buk2.getDisplayName() + " is " + n5;
                continue;
            }
            if (!ResourceTree.isDescendant(buk2.br(), lft.laD) || arrayList.contains(buk2.br())) continue;
            n2 = buk2.br();
            n3 = (Integer)map2.get(n2);
            n4 = gxu2.ccY().sN(n2);
            if (n4 <= 0) {
                assert (false) : "Quantity for " + buk2.getDisplayName() + " is " + n4;
                continue;
            }
            arrayList.add(buk2.br());
            if (n3 == null) {
                dkh.c(5, "SFInventoryQueryManager", "removeInvalidQuestItems() Quest Item " + n2 + " Is Invalid.Adding for removal " + buk2.getGUID());
                map3.put(n2, n4);
                continue;
            }
            if (n4 <= n3) continue;
            map3.put(n2, n4 - n3);
        }
        for (Map.Entry entry : map3.entrySet()) {
            dkh.c(5, "SFInventoryQueryManager", "removeInvalidQuestItems() Removing item " + entry);
            boolean bl2 = this.aU((Integer)entry.getKey(), (Integer)entry.getValue());
            assert (bl2);
        }
        return true;
    }

    private boolean a(iup[] iupArray) {
        assert (iupArray != null);
        assert (iupArray.length > 0);
        int n2 = iupArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.b(iupArray[i2])) continue;
            dkh.c(5, "SFInventoryQueryManager", "lockItems() Could not lock all items in the resourcequeryinfo.");
            dkh.c(5, "SFInventoryQueryManager", "lockItems() " + iupArray[i2]);
            int n3 = iupArray.length;
            for (int i3 = 0; i3 < n3; ++i3) {
                this.a(iupArray[i3]);
            }
            return false;
        }
        return true;
    }

    private boolean b(iup iup2) {
        assert (iup2 != null);
        assert (iup2.apb() != null);
        assert (iup2.apb().length > 0);
        gkw[] gkwArray = iup2.apb();
        int n2 = gkwArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            ajo ajo2 = this.epB.ccX().iA(gkwArray[i2].GUID);
            if (ajo2 == null) {
                dkh.c(5, "SFInventoryQueryManager", "lockItemsInQueryInfo() Item " + gkwArray[i2].GUID + " could not be locked.");
                return false;
            }
            iup2.a(ajo2);
        }
        return true;
    }

    private iup a(int n2, int n3, SFInventoryConstants$ItemStateTypes sFInventoryConstants$ItemStateTypes, List list) {
        assert (n2 > 0);
        assert (n3 > 0);
        assert (sFInventoryConstants$ItemStateTypes != null);
        assert (list != null);
        iup iup2 = new iup();
        iup2.kp(this.epB.getGUID());
        iup2.S(n2);
        iup2.aa(n3);
        int n4 = 0;
        for (aji aji2 : this.epB.ccW().aoX().values()) {
            assert (aji2.xA() != null);
            assert (aji2.xA().getGUID() != null);
            if (!(aji2.xA() instanceof buk)) continue;
            buk buk2 = (buk)aji2.xA();
            assert (buk2.eo() > 0);
            boolean bl2 = false;
            switch (sFInventoryConstants$ItemStateTypes) {
                case ITEM_ATTACHED: {
                    bl2 = !buk2.Xa() || !buk2.WU();
                    break;
                }
                case ITEM_DETACHED: {
                    bl2 = buk2.Xa();
                    break;
                }
                case ITEM_UNSHEATHED: {
                    bl2 = buk2.WU();
                    break;
                }
                default: {
                    dkh.c(5, "SFInventoryQueryManager", "performQuery() Unhandled itemstatetype provided: '" + sFInventoryConstants$ItemStateTypes.name() + "'");
                    bl2 = true;
                }
            }
            if (bl2 || list.contains(buk2.getGUID()) || !ResourceTree.isDescendant(buk2.br(), iup2.br()) || this.epB.isServerObject() && !this.epB.ccX().ix(buk2.getGUID())) continue;
            iup2.c(buk2.WX());
            if ((n4 += buk2.eo()) < iup2.eo()) continue;
            return iup2;
        }
        return null;
    }

    private void a(iup iup2) {
        assert (iup2 != null);
        assert (iup2.apb() != null);
        assert (iup2.apb().length > 0);
        if (iup2.bKv() == null || iup2.bKv().length == 0) {
            dkh.c(5, "SFInventoryQueryManager", "releaseItemLocks() ItemLockIDs array is null or empty.");
            return;
        }
        gkw[] gkwArray = iup2.apb();
        ajo[] ajoArray = iup2.bKv();
        int n2 = gkwArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            this.epB.ccX().a(gkwArray[i2].GUID, ajoArray[i2]);
        }
    }
}

